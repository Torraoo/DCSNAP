package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;
import dcsnap.model.GameMode;
import dcsnap.ui.LanternaVisualizer;
import dcsnap.ui.StartScreen;

public class Application {

    public static void main(String[] args) throws Exception {

        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setInitialTerminalSize(new TerminalSize(160, 48));

        Terminal terminal = factory.createTerminal();
        if (terminal instanceof SwingTerminalFrame frame) {
            frame.setExtendedState(java.awt.Frame.MAXIMIZED_BOTH); // abre logo max
        }

        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();
        screen.setCursorPosition(null);

        try {
            GameMode mode = StartScreen.show(screen);
            if (mode == null) return;

            LanternaVisualizer visualizer = new LanternaVisualizer(screen);
            GameRunner runner = new GameRunner(visualizer, mode);
            runner.run();

        } finally {
            screen.stopScreen();
        }
    }
}
