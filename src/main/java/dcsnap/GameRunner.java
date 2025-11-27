package dcsnap;

public class GameRunner {

    private final GameVisualizer visualizer;
    private Game game;

    public GameRunner(GameVisualizer visualizer) {
        this.visualizer = visualizer;
    }

    public void run() throws Exception {
        boolean start = StartScreen.show();
        if (!start) {
            return;
        }

        this.game = new Game();

        visualizer.init();

        boolean running = true;

        while (running && !game.isFinished()) {

            visualizer.render(game);
            UserAction action = visualizer.pollInput(game);

            if (action == null) {
                continue;
            }

            switch (action.getType()) {
                case PLAY_CARD:
                    game.playCardFromHand(
                            action.getHandIndex(),
                            action.getLocationIndex()
                    );
                    break;

                case END_TURN:
                    game.finishPlaying();
                    break;

                case QUIT:
                    running = false;
                    break;
            }
        }

        visualizer.close();
    }
}
