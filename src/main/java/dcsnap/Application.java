package dcsnap;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;
import dcsnap.model.GameMode;
import dcsnap.ui.GameVisualizer;
import dcsnap.ui.LanternaVisualizer;
import dcsnap.ui.StartScreen;

import javax.swing.*;

public class Application {

    public static void main(String[] args) throws Exception {

        DefaultTerminalFactory factory = new DefaultTerminalFactory();

        Terminal terminal = factory.createTerminal();

        if (terminal instanceof SwingTerminalFrame frame) {
            frame.setTitle("DC SNAP");
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // fullscreen
            frame.setVisible(true);
        }

        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();
        screen.setCursorPosition(null);

        screen.doResizeIfNecessary();
        boolean running = true;

        while (running) {
            GameMode selectedMode = StartScreen.show(screen);
            if (selectedMode == null) {
                running = false;
                break;
            }

            GameVisualizer visualizer = new LanternaVisualizer(screen);
            dcsnap.GameRunner runner = new dcsnap.GameRunner(visualizer, selectedMode);
            runner.run();
        }

        screen.stopScreen();
        terminal.close();
    }
}
