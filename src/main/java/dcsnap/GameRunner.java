package dcsnap;
import dcsnap.input.NavigationType;
import dcsnap.input.UserAction;
import dcsnap.input.UserActionType;
import dcsnap.model.*;
import dcsnap.ui.GameVisualizer;
import dcsnap.ui.StartScreen;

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
                break;
            case VS_BOT:
                this.game = new Game();
                break;
        }

        visualizer.init();
        visualizer.resetSelectionForCurrentPlayer(game);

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

                case PLAY_CARD:
                    game.playCardFromHand(
                            action.getHandIndex(),
                            action.getLocationIndex()
                    );
                    break;

                case END_TURN:
                    game.finishPlaying();
                    visualizer.resetSelectionForCurrentPlayer(game);
                    break;

                case QUIT:
                    running = false;
                    break;
            }
        }

        visualizer.close();
    }
}
