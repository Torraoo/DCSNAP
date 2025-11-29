package dcsnap;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.screen.TerminalScreen;

import dcsnap.model.GameMode;
import dcsnap.ui.GameVisualizer;
import dcsnap.ui.LanternaVisualizer;
import dcsnap.ui.StartScreen;

public class Application {

    public static void main(String[] args) throws Exception {

        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        Terminal terminal = factory.createTerminal();
        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();

        boolean running = true;

        while (running) {

            GameMode selectedMode = StartScreen.show(screen);

            if (selectedMode == null) {
                running = false;
                break;
            }

            GameVisualizer visualizer = new LanternaVisualizer(screen);


            GameRunner runner = new GameRunner(visualizer, selectedMode);
            runner.run();

        }

        screen.stopScreen();
        terminal.close();
    }
}
