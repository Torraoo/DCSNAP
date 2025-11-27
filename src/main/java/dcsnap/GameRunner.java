package dcsnap;

public class GameRunner {


    private final Game game;
    private final GameVisualizer visualizer;

    public GameRunner(Game game, GameVisualizer visualizer) {
        this.game = game;
        this.visualizer = visualizer;
    }

    public void run() throws Exception {

        visualizer.init();

        boolean running = true;

        while (running && !game.isFinished()) {

            visualizer.render(game);

            UserAction action = visualizer.pollInput(game);
            if (action == null) continue;

            switch (action.getType()) {

                case PLAY_CARD ->
                        game.playCardFromHand(
                                action.getHandIndex(),
                                action.getLocationIndex()
                        );

                case END_TURN ->
                        game.endTurn();

                default -> {}
            }
        }

        visualizer.close();
    }

}
