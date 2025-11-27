package dcsnap;

public class Application {
    public static void main(String[] args) throws Exception {
        // show start screen first
        boolean start = StartScreen.show();
        if (!start) {
            // player chose to exit
            return;
        }

        // create game and visualizer (cards screen)
        Game game = new Game();
        GameVisualizer visualizer = new LanternaVisualizer();

        visualizer.init();

        boolean running = true;
        while (running) {
            visualizer.render(game);

            UserAction action = visualizer.pollInput(game);
            if (action != null && action.getType() == UserActionType.QUIT) {
                running = false;
            }

            Thread.sleep(30); // para não comer CPU
        }

        visualizer.close();
    }
}
