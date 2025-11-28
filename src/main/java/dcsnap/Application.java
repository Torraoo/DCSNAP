package dcsnap;

import dcsnap.ui.GameVisualizer;
import dcsnap.ui.LanternaVisualizer;

public class Application {

    public static void main(String[] args) {
        try {
            GameVisualizer visualizer = new LanternaVisualizer();
            GameRunner runner = new GameRunner(visualizer);
            runner.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}