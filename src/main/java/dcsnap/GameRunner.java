package dcsnap;

import dcsnap.input.NavigationType;
import dcsnap.input.UserAction;
import dcsnap.model.Game;
import dcsnap.model.GameMode;
import dcsnap.model.Player;
import dcsnap.ui.GameVisualizer;

public class GameRunner {

    private final GameVisualizer visualizer;
    private final GameMode mode;
    private Game game;

    public GameRunner(GameVisualizer visualizer, GameMode mode) {
        this.visualizer = visualizer;
        this.mode = mode;
    }

    public void run() throws Exception {

        switch (mode) {
            case PVP_LOCAL:
                this.game = new Game();
                game.setupGame();
                break;
        }

        visualizer.init();
        visualizer.resetSelectionForCurrentPlayer(game);
        visualizer.showTurnScreen(game);
        Player quitWinner = null;

        boolean running = true;
        boolean wasRevealing = false;

        while (running && !game.isFinished()) {

            if (game.isRevealing()) {
                if (!wasRevealing) {
                    visualizer.render(game);
                    wasRevealing = true;
                    try { Thread.sleep(350); } catch (InterruptedException ignored) {}
                    continue;
                }

                game.nextReveal();
                visualizer.render(game);

                if (!game.isRevealing() && !game.isFinished()) {
                    wasRevealing = false;
                    visualizer.resetSelectionForCurrentPlayer(game);
                    visualizer.showTurnScreen(game);
                }

                try { Thread.sleep(350); } catch (InterruptedException ignored) {}
                continue;
            }

            wasRevealing = false;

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

                case PLAY_CARD:
                    game.playCardFromHand(action.getHandIndex(), action.getLocationIndex());
                    break;

                case END_TURN:
                    game.finishPlaying();

                    if (game.isFinished()) {
                        break;
                    }

                    if (!game.isRevealing()) {
                        visualizer.resetSelectionForCurrentPlayer(game);
                        visualizer.showTurnScreen(game);
                    }

                    break;

                case SURRENDER:
                    Player quitter = game.getTurnManager().getCurrentPlayer();

                    if (quitter == game.getPlayer1()) {
                        quitWinner = game.getPlayer2();
                    } else {
                        quitWinner = game.getPlayer1();
                    }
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
