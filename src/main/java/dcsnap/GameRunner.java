package dcsnap;

public class GameRunner {

    private final GameVisualizer visualizer;
    private Game game;

    public GameRunner(GameVisualizer visualizer) {
        this.visualizer = visualizer;
    }

    public void run() throws Exception {

        GameMode mode = StartScreen.show();
        if (mode == null) return;

        switch (mode) {
            case PVP_LOCAL:
                this.game = new Game();
                break;
            case VS_BOT:
                this.game = new Game(); // por agora
                break;
        }

        visualizer.init();

        boolean running = true;

        while (running && !game.isFinished()) {

            visualizer.render(game);

            UserAction action = null;
            while (action == null) {
                action = visualizer.pollInput(game);
                if (action == null) {
                    Thread.sleep(30);
                }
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
