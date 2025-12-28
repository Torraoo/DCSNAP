## LDTS_11_3 - DC SNAP

DC SNAP is a two-player, turn-based, text-based card game inspired by *Marvel Snap*, re-themed with DC Comics characters. Two players compete across three locations over six rounds by spending Energy to play cards with **Cost** and **Power**. Each round, both players’ maximum Energy increases by 1 (starting at 1) and refills to the new maximum, while players draw cards up to a hand limit of 7. After both players finish their turns, the game enters a **Reveal Stage** where cards played that round are revealed one-by-one, triggering abilities such as **On Reveal**, **On Going** (always active while on board), **On Move**, and **On Destroy**. Only revealed cards contribute their Power when determining who wins a location. A location is won by having more total Power there; the match is won by controlling at least two of the three locations, and if locations are tied the total board Power is used as a tiebreaker (otherwise the match ends in a draw). Before the match starts, both players select a prebuilt deck in a dedicated deck selection screen, where they can browse decks and inspect cards to understand their strategies and ability text.

This project was developed by *Luis Lima* (*up202407124@gmail.com*), *Gabriela Felgueiras* (*up202406159@edu.fe.up.pt*) and *Luis Torrão* (*up202406471@edu.fe.up.pt*) for the **Software Design and Testing Laboratory (LDTS)** course unit.

---

## Implemented Features

- **Local PvP Mode** - Two human players play on the same machine in alternating turns. Winner is determined by locations won (2/3). If tied, total revealed board Power breaks the tie.

- **Rounds and Energy System** - Match lasts 6 rounds (`TurnManager.maxround`). At the start of each new round, both players gain +1 maximum energy and refill current energy to max, then draw a card.

- **Three-Location Board with Capacity per Side** - The board has three locations (`left`, `middle`, `right`) and each location has two sides (one per player). Each side can hold up to 4 cards (`Location.MAX_CARDS`), and invalid plays are rejected (e.g., full location, not enough energy).

- **Deck Selection with Prebuilt Archetypes** - Before starting Local PvP, both players choose a prebuilt deck. The game includes multiple 12-card archetypes (`DeckFactory`): **Speedsters (Move)**, **Destroy**, **Clog**, **Zoo**, and **Bounce**.

- **Card Model with Multiple Abilities** - Cards store base and current cost/power, revealed state, description text, and a list of abilities (`List<Ability>`), allowing multi-effect cards.

- **Ability System with Triggers and Targeting** - Abilities are composed from small reusable parts:
    - `Effect` (what happens),
    - `TargetSelector` (who/what can be targeted),
    - `TargetCondition` (which targets qualify),
    - `TargetFilter` (refines the chosen targets),
    - `TriggerType` (`ON_REVEAL`, `ON_GOING`, `ON_MOVE`, `ON_DESTROY`).

- **Reveal Stage and Ongoing Recalculation** - After both players end their play step, cards played that round are revealed in order and their On Reveal abilities resolve. Ongoing effects are recalculated after reveals (`Game.recalculateOngoing()`), so `ON_GOING` cards always reflect the current board.

- **Lanterna UI + Custom Visualizer Layer** - Full terminal UI implemented with Lanterna (`LanternaVisualizer`) behind a UI abstraction (`GameVisualizer`), supporting:
    - navigation across hand and locations,
    - play card, end turn, surrender,
    - reveal-stage screens,
    - warnings/errors (not enough energy / location full),
    - card inspect popups.

- **Surrender** - A player may surrender at any time; the opponent immediately wins.

### Screenshots

![Start Screen](img/StartScreen.png)  
![In-Game Board](img/Board.png)  
![Reveal-Stage](img/RevealStage.png)  
![How To Play](img/HowToPlay.png)  
![Warning](img/Warning.png)

---

## Planned Features

- **CPU Opponent / Additional Modes** - Add new game modes (e.g., vs CPU) with a heuristic bot to select plays.
    - Mock-up: *(to be added)*

- **Location Special Rules** - Add location modifiers (e.g., “double power here”, “only low-cost cards”, “on play: do X”).
    - Mock-up: *(to be added)*

- **Custom Deck Builder** - Allow building and saving custom decks from the full card pool.
    - Mock-up: *(to be added)*

- **Undo During Player Turn** - Allow undoing placements before confirming end turn (safe because abilities resolve in Reveal Stage).
    - Mock-up: *(to be added)*

---

## Design

### General Structure (MVC-like + Dependency Inversion)

#### Problem in Context
Lanterna is required for UI rendering, but mixing Lanterna calls directly with game rules would make the project hard to test and hard to extend. We needed a clear separation between **domain logic** (game rules/state), **game loop**, and **rendering/input**.

#### The Pattern
We adopted an MVC-like structure and applied **Dependency Inversion** by introducing an abstraction for the view:
- **Model**: `Game`, `TurnManager`, `Board`, `Location`, `Player`, `Card`.
- **View**: `GameVisualizer` (interface) and `LanternaVisualizer` (Lanterna implementation).
- **Controller/Game Loop**: `GameRunner` consumes input and updates the model while depending only on the `GameVisualizer` interface.

#### Implementation
<p align="center" justify="center">
  <img src="diagrams/MVC.png"/>
</p>
<p align="center">
  <b><i>Fig 1. MVC-like architecture and dependencies</i></b>
</p>

These classes can be found in:
- [Application](../src/main/java/dcsnap/Application.java)
- [GameRunner](../src/main/java/dcsnap/GameRunner.java)
- [GameVisualizer](../src/main/java/dcsnap/ui/GameVisualizer.java)
- [LanternaVisualizer](../src/main/java/dcsnap/ui/LanternaVisualizer.java)
- [Game](../src/main/java/dcsnap/model/Game.java)

#### Consequences
- The core game logic can be tested without Lanterna.
- The UI can be replaced or mocked by implementing `GameVisualizer`.
- Slightly more indirection (interface + implementation), but better maintainability and testability.

---

### Ability System (Strategy Pattern via Composition)

#### Problem in Context
Cards need many different behaviors (move, destroy, bounce, summon, cost/power changes, random effects, ongoing scaling). Hardcoding card behavior inside `Card` or `Game` would create long conditional logic and make new cards hard to add.

#### The Pattern
We applied the **Strategy pattern** using composition:
- `Effect` encapsulates *what happens*.
- `TargetSelector` encapsulates *which targets are considered*.
- `TargetCondition` encapsulates *which targets match*.
- `TargetFilter` encapsulates *how to refine the target list*.
- `TriggerType` controls *when* the ability runs.

An `Ability` composes these strategies, and each `Card` holds a list of abilities.

#### Implementation
<p align="center" justify="center">
  <img src="diagrams/AbilitySystem.png"/>
</p>
<p align="center">
  <b><i>Fig 2. Ability composition using Effect/Selector/Condition/Filter and Trigger</i></b>
</p>

Relevant files:
- [Ability](../src/main/java/dcsnap/ability/Ability.java)
- [Effect](../src/main/java/dcsnap/ability/effect/Effect.java)
- [TargetSelector](../src/main/java/dcsnap/ability/targeting/selector/TargetSelector.java)
- [TargetCondition](../src/main/java/dcsnap/ability/targeting/condition/TargetCondition.java)
- [TargetFilter](../src/main/java/dcsnap/ability/targeting/filter/TargetFilter.java)
- [Card](../src/main/java/dcsnap/model/Card.java)

#### Consequences
- Adding new cards typically only requires composing existing strategies (or adding a small new strategy class).
- Each strategy remains small and unit-testable.
- More classes, but clearer responsibilities and easier extension.

---

### AbilityBuilder (Fluent Builder / Builder Pattern)

#### Problem in Context
Creating an `Ability` requires multiple optional parameters (selector, condition, filter, trigger). Without a builder, card creation would either use a long constructor with many arguments (hard to read and easy to misuse) or many overloaded constructors.

#### The Pattern
We used a **Builder (fluent builder)** to construct `Ability` objects step-by-step, allowing readable ability definitions and safe defaults.

#### Implementation
<p align="center" justify="center">
  <img src="images/UML/AbilityBuilder.png"/>
</p>
<p align="center">
  <b><i>Fig 3. AbilityBuilder used to assemble complex Ability instances</i></b>
</p>

Relevant files:
- [AbilityBuilder](../src/main/java/dcsnap/ability/AbilityBuilder.java)
- [Ability](../src/main/java/dcsnap/ability/Ability.java)
- [CardFactory](../src/main/java/dcsnap/model/CardFactory.java)

#### Consequences
- Card definitions become concise and expressive (e.g., `.selector(...).condition(...).filter(...).trigger(...).build()`).
- Defaults reduce boilerplate and prevent null-handling spread across factories.
- Adds an extra layer of abstraction, but improves readability significantly.

---

### Card & Deck Creation (Factory Pattern)

#### Problem in Context
The game includes many DC cards and multiple deck archetypes. Duplicating construction logic across the codebase would make balancing and maintenance difficult.

#### The Pattern
We applied the **Factory pattern**:
- `CardFactory` centralizes card definitions.
- `DeckFactory` centralizes prebuilt deck construction using those cards.

#### Implementation
<p align="center" justify="center">
  <img src="images/UML/Factories.png"/>
</p>
<p align="center">
  <b><i>Fig 4. CardFactory and DeckFactory centralizing game content</i></b>
</p>

Relevant files:
- [CardFactory](../src/main/java/dcsnap/model/CardFactory.java)
- [DeckFactory](../src/main/java/dcsnap/model/DeckFactory.java)
- [Deck](../src/main/java/dcsnap/model/Deck.java)

#### Consequences
- One place to tweak card balance and deck lists.
- Easy to add new archetypes or swap card compositions.
- `CardFactory` becomes large as the roster grows (see code smells).

---

### Turn Flow and Reveal Stage (Centralized State / Small State Machine)

#### Problem in Context
The game requires a strict phase flow: P1 plays → P2 plays → reveal cards → start next round (energy growth/refill + draw). Scattering this logic across UI and model would make it error-prone and hard to evolve.

#### The Pattern
We centralized phase transitions in `TurnManager`, which behaves like a small **state machine** using internal state (`isPlayer1Turn`, `revealing`, `revealIndex`) and a round list of played cards.

#### Implementation
<p align="center" justify="center">
  <img src="images/UML/TurnFlow.png"/>
</p>
<p align="center">
  <b><i>Fig 5. TurnManager controlling play phase, reveal phase, and round transitions</i></b>
</p>

Relevant files:
- [TurnManager](../src/main/java/dcsnap/model/TurnManager.java)
- [Game](../src/main/java/dcsnap/model/Game.java)

#### Consequences
- Turn/reveal transitions are concentrated in one place, simplifying `GameRunner`.
- Reveal order and round transitions are easier to reason about and test.
- Uses flags instead of explicit State objects (could be improved with a full State pattern).

---

## Known-code smells

- **Long `CardFactory`** - Many `createX()` methods in one file. This becomes harder to navigate as the roster grows.
- **Repetition in Ability Wiring** - Multiple cards repeat similar selector/condition/filter combinations.
- **Primitive Obsession for Energy/Rounds** - Energy and rounds are plain integers scattered across model code.
- **Reveal Stage Flags** - Reveal is represented by a boolean flag and index counters instead of explicit phase/state classes.
- **Reference-based Containment Checks** - Some location checks depend on reference equality (`==`) semantics.

---

## Testing

- Unit tests are written in **JUnit 5**, using **Mockito** where mocking reduces setup complexity.
- The test suite covers:
    - core model logic (`Game`, `TurnManager`, `Board`, `Location`, `Player`, `Card`),
    - ability composition and triggering (`Ability`, `TriggerType`),
    - effects (move, destroy, summon, bounce, cost/power changes),
    - selectors/filters/conditions,
    - input representation (`UserAction`).

### Screenshot of coverage report
<p align="center" justify="center">
  <img src="tests/coverage/coverage.png"/>
</p>
<p align="center">
  <b><i>Fig 6. Code coverage report</i></b>
</p>

### Link to mutation testing report
[Mutation tests](tests/mutation-report/index.html)

---

## Self-evaluation

- *Luis Lima (up202407124)*: 34%
- *Gabriela Felgueiras (up202406159)*: 33%
- *Luis Torrão (up202406471)*: 33%
