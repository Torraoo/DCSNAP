package dcsnap;


class GameRunner {

    private final Game game;
    private final GameVisualizer visualizer;

    public GameRunner(Game game, GameVisualizer visualizer) {
        this.game = game;
        this.visualizer = visualizer;
    }


    public void run() throws Exception {
        // Initialize visual layer (lantern, future GUI, etc.)
        visualizer.init();

        boolean running = true;

        while (running && !game.isFinished()) {
            // 1) Draw current game state
            visualizer.render(game);

            // 2) Ask visualizer for a user action (may be null if no input yet)
            UserAction action = visualizer.pollInput(game);
            if (action == null) {
                // No input this frame, continue loop
                continue;
            }

            // 3) Interpret and apply action
            switch (action.getType()) {
                case PLAY_CARD -> {
                    // Play a card from the current player's hand onto a location
                    // The Game decides if this is valid (energy, slots, etc.)
                    game.playCardFromHand(
                            action.getHandIndex(),
                            action.getLocationIndex()
                    );
                }

                case END_TURN -> {
                    // Current player finishes their turn
                    game.getTurnManager().nextTurn();
                }


                case QUIT -> {
                    // Exit the main loop, closing the visualizer
                    running = false;
                }

                default -> {
                    // If new action types are added and not handled yet,
                    // do nothing by default to avoid crashing.
                }
            }
        }

        // Close visual resources
        visualizer.close();
    }
}
