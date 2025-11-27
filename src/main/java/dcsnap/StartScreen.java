package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;

public class StartScreen {


    public static boolean show() {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        Screen screen = null;

        try {
            // vertical-ish terminal
            factory.setInitialTerminalSize(new TerminalSize(90, 40));
            screen = factory.createScreen();
            screen.startScreen();
            screen.setCursorPosition(null);

            boolean running = true;
            boolean startGame = false;

            while (running) {
                screen.clear();
                TextGraphics g = screen.newTextGraphics();

                TerminalSize size = screen.getTerminalSize();
                int centerX = size.getColumns() / 2;
                int centerY = size.getRows() / 2;

                // Title
                String title = "DC SNAP";
                g.putString(centerX - title.length() / 2, centerY - 4, title);

                String option1 = "[1] Player Vs BOT";
                String option2 = "[2] 1 vs 1 (2 Players)";
                g.putString(centerX - option1.length() / 2, centerY - 1, option1);
                g.putString(centerX - option2.length() / 2, centerY + 1, option2);

                // play "button"
                String play = "[ PLAY ]";
                g.putString(centerX - play.length() / 2, centerY, play);

                // hint text
                String hint = "Press ENTER to play  |  ESC to exit";
                g.putString(centerX - hint.length() / 2, centerY + 4, hint);

                screen.refresh();

                // wait for key
                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.EOF) {
                    startGame = false;
                    running = false;
                } else if (key.getKeyType() == KeyType.Enter) {
                    // start game
                    startGame = true;
                    running = false;
                } else if (key.getKeyType() == KeyType.Escape) {
                    // exit
                    startGame = false;
                    running = false;
                }
            }

            return startGame;

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (screen != null) {
                try {
                    screen.stopScreen();
                } catch (IOException ignored) {}
            }
        }
    }
}
