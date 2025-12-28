# LDTS_11_3 – DC SNAP

DC SNAP is a two-player, turn-based, text-based card game inspired by Marvel Snap, but starring DC Comics characters. Each player plays with a deck of superhero and villain cards and competes over three locations across six rounds. Cards have a cost, a power value, and **On Reveal** abilities that can buff allies, debuff enemies, move cards between locations, manipulate energy, and more.

The game runs fully in the terminal using **Lanterna**, with a custom visualization layer that handles the board, hand navigation, and reveal animations. Internally, the project follows an MVC-like architecture with a clear separation between game logic, game loop, and rendering.

This project was developed by *Luis Lima* (*up202407124@gmail.com*), *Gabriela Felgueiras* (*up202406159@edu.fe.up.pt*) and *Luis Torrão* (*up202406471@edu.fe.up.pt*) for the **Software Design and Testing Laboratory (LDTS)** course unit.

---

## IMPLEMENTED FEATURES

- **Local PvP Mode**  
  Two human players play on the same machine in alternating turns. Whoever wins two out of the three locations wins in case of a tie the player with most total power wins

- **Energy System and Rounds**
    - The game is played over 6 rounds.
    - At the start of each round, players increase their maximum energy and refill their current energy.
    - Each card has a cost; players can only play cards if they have enough energy.
    - Energy is managed by `Player` and updated by `TurnManager` between rounds.

- **Three-Location Board**
    - The board consists of three locations: `left`, `middle`, and `right` (see `Board` and `Location`).
    - Each location has a limited capacity per side.
    - Trying to play a card into a full location fails and shows an error message in the UI.

- **Card and Ability System (Strategy-Based)**
    - `Card` stores base power, base cost, current power/cost, description, and a list of `Ability`.
    - Each `Ability` is composed of:
        - an `Effect` (what happens),
        - a `TargetSelector` (which targets are considered),
        - and a `TargetCondition` (which targets actually match).
    - This enables complex behaviors while reusing a small set of effects, selectors, and conditions.
    - Examples:
        - **Batman**: gives +2 Power to other allied cards in the same location.
        - **Joker**: destroys all cards in the location and then doubles his own power.
        - **Green Arrow**: reduces the cost of all cards in your hand by 1.
        - **Flash / Deathstroke / Reverse Flash / Scarecrow / Lex Luthor**: conditional destruction or power changes based on power/cost comparisons.
        - **Beast Boy**: summons a Gorilla into a random eligible location.
        - **Two-Face / Black Adam**: move themselves to the opponent’s side using `GoToOtherSideEffect`.
        - **Cyborg / Darkseid**: manipulate max energy and power.
        - **Possible Synergies**: Card Abilities can complement eachother to combine into a great strategy to win the game!

- **Reveal Phase and Game Flow**
    - When both players finish playing cards, the game enters a **reveal phase**.
    - `TurnManager` keeps an ordered list of cards played in the round (`cardsPlayedThisRound`) and reveals them one by one.
    - For each revealed card, `TurnManager.revealNext()` calls `Card.activate()`, which in turn executes all of its abilities.
    - After all reveals are processed, the next round is started, energy is updated, and players draw new cards.

- **Game Loop and Separation of Concerns**
    - `Application` configures Lanterna, creates the terminal screen, and shows a start menu (`StartScreen`).
    - `GameRunner` implements the main **game loop**:
        - renders the game through `GameVisualizer`,
        - polls input into `UserAction`,
        - updates the `Game` state (playing cards, ending turns, surrendering),
        - coordinates the reveal phase, and game over screen.
    - `GameVisualizer` is an interface; `LanternaVisualizer` is one concrete implementation.
    - This separation makes it possible to change the UI (e.g., for tests or a future GUI) without changing the core game logic.

- **Text-Based UI with Lanterna**
    - `LanternaVisualizer` uses Lanterna to render:
        - the board with three locations,
        - each player’s hand,
        - energy and round information,
        - messages and pop-up errors.
        - Inspecting the card for more information pop-up
    - Navigation uses arrow keys (or similar mappings) to move between locations and cards in hand.
    - When something is invalid (e.g., not enough energy or location full), the visualizer calls `showErrorMessage(...)`.

- **Surrender and Game Over**
    - A player can surrender via a `UserAction` of type `SURRENDER`.
    - `GameRunner` handles this action and immediately declares the other player as the winner.
    - When the maximum number of rounds is reached, `Game` uses `Board.getWinner(...)` to determine the winner based on location control, and `GameVisualizer.showGameOver(...)` displays the result.


### Screenshots

Below are several screenshots illustrating the game during different stages:

#### **Start Screen**
The initial menu where players choose the game mode.
![Start Screen](images/screenshots/StartScreen.png)

#### **In-Game Board**
Shows energy values, and the three locations during normal gameplay.
![Game Board](images/screenshots/Board.png)

#### **Reveal Phase**
Cards being revealed in order, triggering their abilities.
![Reveal Phase](images/screenshots/RevealStage.png)

#### **Game Over Screen**
Final board state and the winning player.
![Game Over](images/screenshots/GameOver.png)

#### **ERROR- Not Enough Energy**
Shown when the player tries to play a card without sufficient energy.
![img.png](img.png)

#### **ERROR- Full Location**
Shown when the player tries to play a card in a location that has no remaining space.
![img_1.png](img_1.png)
---

## PLANNED FEATURES

- **“How to Play” Screen**
    - Add a help screen accessible from the main menu and/or during the match.
    - Explains:
        - basic rules (rounds, energy, locations, reveal phase),
        - controls (navigation keys, play card, end turn, surrender),
        - and the meaning of any symbols.
    - Implemented at the `GameVisualizer` level, so the core `Game` and `TurnManager` logic remains unchanged.

- **Additional Triggers (On Destroy / On Move / etc.)**
    - Extend the ability system with triggers other than “On Reveal”, for example:
        - *On Destroy* – when this card is destroyed.
        - *On Move* – when this card changes location.
    - Possible design:
        - Add a `TriggerType` enum and let each `Ability` specify its trigger.
        - Have `Game` / `TurnManager` call the appropriate abilities when events happen.
    - This reuses existing `Effect`, `TargetSelector` and `TargetCondition` classes.

- **CPU Opponent and Additional Game Modes**
    - Introduce new `GameMode` values (e.g. `VS_CPU_EASY`, `VS_CPU_HARD`).
    - Implement a simple CPU controller that:
        - inspects its hand and remaining energy,
        - chooses cards to play based on a deterministic heuristic (play the highest-power affordable card, etc.).
    - The CPU logic would live in a separate class (e.g. `CpuController`), keeping `GameRunner` and `Game` clean and reusable.

- **Location Abilities and Special Effects**
    - Extend `Location` to support special rules, e.g.:
        - power multipliers (double power here),
        - cost restrictions (only cheap cards allowed),
        - extra triggers when a card is played or moved into the location.
    - Possible design:
        - Introduce `LocationEffect` or reuse `Effect` configured for locations.
        - Let `Board` or `Location` call those effects at appropriate times (start of round, when a card enters, etc.).

- **Deck Builder and Predefined Decks**
    - Add a “Deck Builder” accessible from the start menu.
    - Players can:
        - browse all available cards (through `CardFactory`),
        - select a fixed number of cards to form a custom deck.
    - Developers provide predefined decks (e.g. “Justice League”, “Villains”, “Teen Titans”).
    - Technically:
        - extend `DeckFactory` with methods like `createStarterDeck()`, `createVillainsDeck()`, etc.
        - update `StartScreen` to let the player choose between standard and custom decks.
- **Undo / Take Back Actions**
    - Allow players to undo actions during their turn, such as removing a card they just placed before ending the turn.
    - Useful for correcting mistakes or experimenting with different plays.
    - Requires tracking the player's actions during the turn (card placements, energy changes, hand changes).
    - Technically feasible because abilities only trigger during the reveal phase; actions are reversible as long as the turn has not been locked in.
    - Possible design:
        - Maintain an action history stack to revert changes (similar to a command pattern).
        - Extend `GameRunner`, `Game`, and `Board` to support rollback operations.
        - Update the UI to show that actions are temporary until the player ends the turn.

---

## DESIGN

In this section we describe the main design decisions and patterns used in DC SNAP.



### 1. Overall Architecture: MVC + Game Loop

**Problem in Context**

We needed a clear separation between the game’s domain logic (rules, turns, cards), the game loop, and the user interface.  
Mixing Lanterna calls directly into the game logic would make it hard to test behavior, change the UI, or add new modes.

**The Pattern**

We followed an MVC-like architecture:

- The **Model** is represented by classes such as `Game`, `TurnManager`, `Board`, `Location`, `Player`, and `Card`.
- The **View** is abstracted by the `GameVisualizer` interface and implemented by `LanternaVisualizer`.
- The **Controller / Game Loop** is implemented in `GameRunner`, which continuously:
    - renders the current state using `GameVisualizer.render(game)`
    - polls input using `GameVisualizer.pollInput(game)`
    - and applies changes to the `Game` by calling methods such as `tryPlayCard`, `finishPlaying`, and `isFinished`.

This separation helps us respect SOLID principles:
- **SRP**: each class has a focused responsibility.
- **OCP**: we can add another visualizer (for tests or another GUI) without changing `GameRunner` or `Game`.
- **DIP**: `GameRunner` depends on the `GameVisualizer` abstraction, not on Lanterna itself.

**Implementation**

![Architecture Diagram](images/UML/diagrams/architecture.svg)

Main classes involved:

- [`Application`](../src/main/java/dcsnap/Application.java) – creates the terminal, shows `StartScreen`, and creates a `GameRunner`.
- [`GameRunner`](../src/main/java/dcsnap/GameRunner.java) – main loop, reading `UserAction`s and updating the `Game`.
- [`GameVisualizer`](../src/main/java/dcsnap/ui/GameVisualizer.java) – UI abstraction.
- [`LanternaVisualizer`](../src/main/java/dcsnap/ui/LanternaVisualizer.java) – concrete Lanterna implementation.
- [`Game`](../src/main/java/dcsnap/model/Game.java) – core game state and API (play card, finish turn, reveal status, winner).
- [`TurnManager`](../src/main/java/dcsnap/model/TurnManager.java) – turn and reveal phase management.
- [`Board`](../src/main/java/dcsnap/model/Board.java) and [`Location`](../src/main/java/dcsnap/model/Location.java) – positional model.
- [`Player`](../src/main/java/dcsnap/model/Player.java) – manages deck, hand, energy.

**Consequences**

- The game loop and UI are clearly separated from the game rules.
- We can test `Game` and `TurnManager` logic without depending on Lanterna.
- It would be feasible to plug other UIs by providing another implementation of `GameVisualizer`.
- The main trade-off is the increased number of classes, but this cost is acceptable given the improvement in clarity and testability.

---

### 2. Ability System: Strategy Pattern and Composition

**Problem in Context**

We wanted many different card abilities: destruction, buffs, cost changes, summoning cards, moving cards, random behavior, and more.  
Hardcoding each ability directly in `Card` or `Game` would quickly violate the Open/Closed Principle and make it hard to introduce new cards.

**The Pattern**

We applied the **Strategy pattern** and composition:

- `Effect` encapsulates **what** happens (e.g., `DestroyEffect`, `ChangePowerEffect`, `SummonCardEffect`, `MoveEffect`, `ChangePlayerMaxEnergyEffect`, …).
- `TargetSelector` encapsulates **which targets are considered** (e.g., `MySideLocationTargetSelector`, `OpponentSideTargetSelector`, `MyHandTargetSelector`, `OpponentHandTargetSelector`, `RandomEligibleLocationTargetSelector`, …).
- `TargetCondition` encapsulates **extra filters**, such as `NotItselfTargetCondition`, `ComparePowerTargetCondition`, `CompareCostTargetCondition`, and custom logic like `RandomizeTargetCondition(percentage)`.
- Another important element of this design is the `Target` interface. Both `Card` and other game entities implement `Target`, which means that the same `Effect`, `TargetSelector` and `TargetCondition` infrastructure can be reused to affect different aspects of the game (e.g., cards, players, locations etc.). This keeps the ability system very generic and avoids hard-coding separate logic for “card effects” versus “player effects”.

Each `Ability` object combines these three strategies.  
Each `Card` holds a list of `Ability` objects, allowing multi-part abilities (e.g. buff + destroy, or energy change + power change).

**Implementation**

![Ability Strategy Diagram](images/UML/diagrams/Ability.svg)

Main classes:

- [`Ability`](../src/main/java/dcsnap/ability/Ability.java)
- [`Effect`](../src/main/java/dcsnap/ability/effect/Effect.java) and implementations such as:
    - `DestroyEffect`, `ChangePowerEffect`, `ChangeCostEffect`,
    - `SummonCardEffect`, `BounceEffect`, `MoveEffect`,
    - `ChangePlayerMaxEnergyEffect`, `ChangePowerForEachEffect`, `DrawCardEffect`, etc.
- [`TargetSelector`](../src/main/java/dcsnap/ability/targeting/TargetSelector.java) and implementations such as:
    - `MySideLocationTargetSelector`, `OpponentSideTargetSelector`, `BothSidesLocationTargetSelector`,
    - `MyHandTargetSelector`, `OpponentHandTargetSelector`, `AllCardsTargetSelector`,
    - `RandomEligibleLocationTargetSelector`, `MyPlayerTargetSelector`, `OtherPlayerTargetSelector`, etc.
- [`TargetCondition`](../src/main/java/dcsnap/ability/targeting/TargetCondition.java) and implementations such as:
    - `AlwaysTrueTargetCondition`, `NotItselfTargetCondition`,
    - `ComparePowerTargetCondition`, `CompareCostTargetCondition`,
    - `ComparePowerToBaseTargetCondition`, `RandomizeTargetCondition`, `NotItsLocationTargetCondition`, …

Example usage in [`CardFactory`](../src/main/java/dcsnap/model/CardFactory.java):

- `createJoker()` combines:
    - `DestroyEffect` + `MySideLocationTargetSelector` + `NotItselfTargetCondition`
    - `ChangePowerEffect(MULTIPLY, 2)` + `SelectSelf` + `AlwaysTrueTargetCondition`

**Consequences**

- Adding new cards usually does **not** require changing existing core classes, only adding new small strategies or card factory methods.
- The system is very extensible: new effects, selectors, and conditions can be plugged in and combined freely.
- The trade-off is a larger number of small classes, but this improves readability and keeps each concern small and testable.

---

### 3. Card & Deck Creation: Factory Pattern

**Problem in Context**

We needed to define many DC-themed cards with different combinations of effects, selectors, and conditions. Copy-pasting similar construction code across the project would be fragile and hard to maintain.

**The Pattern**

We applied the **Factory pattern**:

- `CardFactory` centralizes card construction (e.g. `createBatman()`, `createJoker()`, `createGreenLantern()`, etc.).
- `DeckFactory` (used in `Game.setupGame()`) builds decks from those card definitions.

This makes it easy to adjust card balance or abilities in one place and to reuse them across decks and game modes.

**Implementation**

![Factory Diagram](images/UML/diagrams/factories.svg)

Main classes:

- [`CardFactory`](../src/main/java/dcsnap/model/CardFactory.java)
    - Contains methods like `createBatman()`, `createSuperman()`, `createJoker()`, `createDarkseid()`, `createScarecrow()`, etc.
- [`DeckFactory`](../src/main/java/dcsnap/model/DeckFactory.java)
    - Contains methods such as `createTestDeck()` that assemble lists of cards from `CardFactory` **(More will be added in the future)**.
- [`Card`](../src/main/java/dcsnap/model/Card.java)

**Consequences**

- Card definitions are centralized and easier to tweak or extend.
- Future features such as the Deck Builder can reuse `CardFactory` and `DeckFactory` without changing core logic.
- The main drawback is that `CardFactory` can become long; to mitigate this, we could split it into separate files.

---

### 4. Turn and Reveal Management: TurnManager as a Small State Machine

**Problem in Context**

The game requires managing:

- which player is currently active,
- when both players have finished playing for the round,
- when the reveal phase starts and ends,
- when to move to the next round, update energy, and draw cards.

Embedding all of this in `Game` or `GameRunner` would make those classes complex and hard to reason about.

**The Pattern**

We encapsulated this logic in `TurnManager`, which behaves like a small state machine for the turn and reveal phases:

- Tracks `roundNumber`, `maxround`, `isPlayer1Turn`, and `revealing`.
- Records which cards were played in the current round in `cardsPlayedThisRound`.
- Starts the reveal phase when both players have finished playing.
- Sequentially reveals cards and activates their abilities through `revealNext()`.
- After the reveal ends, increments round, refills energy, and allows the next turn.
- Using this small state machine helps us then make effects that changes the state like adding turns or removing some as well as tracking the played cards by turn

**Implementation**

![Turn Flow Diagram](images/UML/diagrams/turn-sequence.svg)

Main classes and methods:

- [`TurnManager`](../src/main/java/dcsnap/model/TurnManager.java)
    - `cardPlayed(Card)`
    - `finishPlaying(Player)`
    - `startRevealPhase()`
    - `revealNext()`
    - `nextTurn()` and `startTurn()`
- [`Game`](../src/main/java/dcsnap/model/Game.java)
    - `tryPlayCard(int handIndex, int locationIndex)`
    - `finishPlaying()`
    - `isRevealing()` and `nextReveal()`
- [`GameRunner`](../src/main/java/dcsnap/GameRunner.java)
    - sees whether `game.isRevealing()` and calls `visualizer.showRevealStageStart(game)`.

**Consequences**

- Turn and reveal logic is isolated from both UI and card logic.
- The reveal sequence is easy to change or extend (e.g. different reveal orders).
- This provides a good basis for future extensions (extra triggers, or a true State pattern implementation for game phases).

---

## KNOWN CODE SMELLS

1. **Long `CardFactory`**
    - Many `create[CharacterName]()` methods in a single class.
    - Harder to navigate and maintain as more cards are added.
    - Possible improvement: split into multiple thematic factories.

2. **Repetition in Ability Setup**
    - Many factory methods repeat similar patterns when constructing abilities.
    - Possible improvement: small helper methods or builders for common patterns (e.g. “buff all allies here”, “destroy low-power enemies here”).

3. **Primitive Obsession for Rounds and Energy**
    - Round numbers and energy are plain integers.
    - Possible improvement: small value types or enums for clearer semantics (e.g. `Round`, `TurnPhase`).

4. **Boolean Flag for Reveal State**
    - `TurnManager` uses a boolean `revealing`.
    - Applying the State pattern with explicit phase classes (e.g. `PlayerTurnState`, `RevealState`) could further clarify the flow.

5. **Limited Support for Cross-Round / End-of-Game Effects**
    - Our current design makes it hard to implement some more complex “Marvel Snap–style” cards whose effects depend on information accumulated across multiple rounds (for example, “at the end of the game, gain +4 Power for each card destroyed this match”).
    - We do not have a dedicated component to persist and expose rich game history (number of cards destroyed, cards moved, triggers fired, etc.), so these kinds of abilities would either require ad-hoc fields in `Game` / `TurnManager` or awkward workarounds.
    - Possible improvement: introduce a small “GameEventLog” or “Statistics” component that records key events every round and can be queried by abilities, making these effects easier to implement and test.

---

# TESTING

- Unit tests are written in **JUnit 5**.

- Our test suite covers the entire game architecture, including:

  ### **Core Gameplay Logic**
    - `Game.tryPlayCard()`  
      Validates:
        - invalid indices,
        - cost checking (`NOT_ENOUGH_ENERGY`),
        - full locations (`LOCATION_FULL`),
        - success path (energy deduction, card removal, `cardPlayed()` registration).
    - `Game.getOwnerof()`  
      Checks hand, board and deck ownership resolution.
    - `Game.finishPlaying()`  
      Ensures correct delegation to `TurnManager.finishPlaying()`.

  ### **Turn & Reveal System**
    - `TurnManager` tests validate:
        - turn alternation (player1 → player2 → reveal),
        - reveal sequencing (`revealNext()` activates abilities in order),
        - automatic `nextTurn()` transition,
        - energy increment each turn,
        - hand refill (`drawCard()`),
        - `startGame()` initialization,
        - cleaning of cards played each round.

  ### **Board & Location Model**
    - `BoardTest` covers:
        - getter correctness,
        - location aggregation (`getCards()`, `getAllCards()`),
        - removal delegation,
        - index validation.

    - `LocationTest` verifies:
        - correct initialization,
        - capacity rules (max 4 cards),
        - player isolation,
        - `contains()`,
        - `removeCard()`,
        - `getPower()` only counts revealed cards.

  ### **Player Model**
    - Drawing mechanics (`drawCard()` success, empty deck, full hand).
    - Hand management (`addToHand()` with capacity rules).
    - Energy system (`refillEnergy()`, `incrementMaxEnergy()`).

  ### **Card & Ability System**
    - `CardTest` validates:
        - base values,
        - independence between base and current stats,
        - `activate()` delegating to all abilities.

    - `AbilityTest` ensures:
        - target selection,
        - condition filtering,
        - effect activation only on valid targets.

---

## **Effect Tests**

All effect implementations are fully unit tested:

- **BounceEffect**
    - Returns card to owner's hand.
    - Fails gracefully if hand is full (no removal from board).

- **ChangeCostEffect**
    - Covers all operations (`SET`, `ADD`, `MULTIPLY`).
    - Tests clamping to range 0–6.
    - Validates negative/overflowed intermediate values.

- **ChangePlayerMaxEnergyEffect**
    - Ensures correct application of ADD / MULTIPLY / SET.
    - Handles multiplication by 0 or 1.
    - Ignores non-player targets.

- **ChangePowerEffect / ChangePowerForEachEffect**
    - Covers ADD / MULTIPLY / SET.
    - Tests negative power, multiplication edge cases.

- **DrawCardEffect**
    - Works only when the target is a Player.
    - Non-player targets do nothing.

- **DestroyEffect**
    - Removes card from the board.
    - Does nothing for non-card targets.
    - Handles null-board scenarios safely.

- **GoToOtherSideEffect**
    - Moves card between players.
    - Handles:
        - no owner,
        - full destination side,
        - move failure rollback,
        - non-card targets.

- **MoveEffect**
    - Validates owner lookup.
    - Ensures correct removal and placement.
    - Prevents move when destination is full or owner is unknown.

- **SummonCardEffect**
    - Spawns token cards on a chosen location.
    - Accepts null owner if source has none.
    - Ignores non-location targets.

---

## **TargetSelector Tests**

Each selector is validated with mocks covering both normal and edge cases:

- **AllCardsTargetSelector** – returns every card on the board.
- **BothSidesLocationTargetSelector** – selects all cards in the same location as the source.
- **MyHandTargetSelector** – selects only the owner’s hand cards.
- **MyPlayerTargetSelector** – returns the owner player as the only target.
- **MySideLocationTargetSelector** – selects only owner’s cards in the same location.
- **MySideTargetSelector** – all cards belonging to the owner across all locations.
- **OpponentHandTargetSelector** – returns opponent’s hand cards depending on source owner.
- **OpponentSideLocationSelector** – opponent cards in the same lane.
- **OpponentSideTargetSelector** – all opponent cards, independent of location.
- **RandomEligibleLocationTargetSelector**
    - tests deterministic selection using injected mock RNG,
    - ensures empty when no valid locations exist,
    - tests missing owner behaviour.
- **SelectSelf** – always returns the source as sole target.

---

## **TargetCondition Tests**

- **AlwaysTrueTargetCondition** – trivially returns true.
- **NotItselfTargetCondition** – excludes the source.
- **CompareCostTargetCondition** – LESS / MORE / EQUAL with edge cases.
- **CompareCostToBaseTargetCondition** – compares current vs base cost.
- **ComparePowerTargetCondition** – symmetrical to cost tests.
- **ComparePowerToBaseTargetCondition** – current vs base power.
- **RandomizeTargetCondition**
    - deterministic 0% and 100% tests,
    - statistical distribution test with 10,000 iterations,
    - invalid percentage checks.

---

## **Factories**

### **CardFactory**
Every card creation method is tested for:
- correct name,
- correct base stats,
- correct ability count and types,
- special abilities (e.g., `SummonCardEffect`, `DestroyEffect`).

### **DeckFactory**
Tests ensure:
- correct deck size (12 cards),
- all items are `Card`,
- all cards are distinct instances.

---

## **Input System**
`UserActionTest` verifies creation and internal representation of:
- `PLAY_CARD`,
- `END_TURN`,
- `SURRENDER`,
- navigation actions for hand and board.

---

## Coverage

- Coverage was measured using **IntelliJ**.
- Screenshot:   
  ![Coverage](tests/coverage/coverage.png)

---

## Mutation Testing

- Mutation testing was performed with **PIT**.
- Full HTML report available at:
  `tests/mutation-report/index.html`

---

## SELF-EVALUATION

- *Luis Lima (up202407124)*: 34% – Core game logic, `Game`, `TurnManager`, `Board`, `Abilities`, `CardFactory`,and turn flow.
- *Gabriela Felgueiras (up202406159)*: 33% – Lanterna UI, `GameVisualizer`, `LanternaVisualizer`, start screen, error messages, documentations/diagrams.
- *Luis Torrao (up20206471)*: 33% – Card design and implementation (`effects`, `selectors`) and testings.

