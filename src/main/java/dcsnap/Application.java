package dcsnap;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;
import dcsnap.model.GameMode;
import dcsnap.ui.DeckSelectScreen;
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

            DeckSelectScreen.DeckSelection selection = null;
            if (selectedMode == GameMode.PVP_LOCAL) {
                selection = DeckSelectScreen.show(screen);
                if (selection == null) continue;
            }

            GameVisualizer visualizer = new LanternaVisualizer(screen);
            GameRunner runner = new GameRunner(
                    visualizer,
                    selectedMode,
                    selection != null ? selection.deckP1 : null,
                    selection != null ? selection.deckP2 : null
            );
            runner.run();
        }

        screen.stopScreen();
        terminal.close();
    }
}
