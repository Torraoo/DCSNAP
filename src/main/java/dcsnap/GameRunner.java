package dcsnap;

import dcsnap.input.NavigationType;
import dcsnap.input.UserAction;
import dcsnap.model.*;
import dcsnap.ui.GameVisualizer;
import dcsnap.model.Deck;

public class GameRunner {

    private final GameVisualizer visualizer;
    private final GameMode mode;
    private Game game;
    private final Deck deck1;
    private final Deck deck2;

    public GameRunner(GameVisualizer visualizer, GameMode mode, Deck deck1, Deck deck2) {
        this.visualizer = visualizer;
        this.mode = mode;
        this.deck1 = deck1;
        this.deck2 = deck2;
    }

    public void run() throws Exception {

        switch (mode) {
            case PVP_LOCAL:
                this.game = new Game();
                if (deck1 != null && deck2 != null) game.setupGame(deck1, deck2);
                else game.setupGame();
                break;
        }

        visualizer.init();
        visualizer.resetSelectionForCurrentPlayer(game);
        visualizer.showTurnScreen(game);

        Player quitWinner = null;
        boolean running = true;

        while (running && !game.isFinished()) {

            visualizer.render(game);
            UserAction action = visualizer.pollInput(game);
            if (action == null) continue;

            switch (action.getType()) {
                case NAVIGATION:
                    if (action.getNavigationType() == NavigationType.LOCATION) {
                        visualizer.moveLocation(action.getDelta(), game);
                    } else if (action.getNavigationType() == NavigationType.HAND) {
                        visualizer.moveHand(action.getDelta(), game);
                    }
                    break;

                case PLAY_CARD: {
                    PlayResult result = game.tryPlayCard(
                            action.getHandIndex(),
                            action.getLocationIndex()
                    );

                    switch (result) {
                        case SUCCESS:
                            break;

                        case NOT_ENOUGH_ENERGY:
                            visualizer.showErrorMessage("Not enough energy to play this card.");
                            break;

                        case LOCATION_FULL:
                            visualizer.showErrorMessage("That location is full!");
                            break;

                        case INVALID:
                            visualizer.showErrorMessage("Cannot play this card.");
                            break;
                    }
                    break;
                }

                case END_TURN:
                    game.finishPlaying();

                    if (game.isFinished()) {
                        running = false;
                        break;
                    }

                    if (game.isRevealing()) {
                        visualizer.showRevealStageStart(game);

                        if (game.isFinished()) {
                            running = false;
                            break;
                        }
                    }

                    visualizer.resetSelectionForCurrentPlayer(game);
                    if (!game.isFinished()) {
                        visualizer.showTurnScreen(game);
                    }
                    break;

                case SURRENDER:
                    Player quitter = game.getTurnManager().getCurrentPlayer();
                    quitWinner = (quitter == game.getPlayer1())
                            ? game.getPlayer2()
                            : game.getPlayer1();
                    running = false;
                    break;
            }
        }

        if (quitWinner != null) {
            visualizer.showSurrenderWin(quitWinner);
        } else if (game.isFinished()) {
            visualizer.showGameOver(game);
        }
    }
}
