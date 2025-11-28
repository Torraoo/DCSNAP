package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import dcsnap.model.GameMode;

import java.io.IOException;

public class StartScreen {


    public static GameMode show() {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        Screen screen = null;

        try {
            // vertical-ish terminal
            factory.setInitialTerminalSize(new TerminalSize(90, 40));
            screen = factory.createScreen();
            screen.startScreen();
            screen.setCursorPosition(null);

            boolean running = true;
            boolean inModeMenu = false;
            GameMode chosenMode = null;

            while (running) {
                screen.clear();
                TextGraphics g = screen.newTextGraphics();

                TerminalSize size = screen.getTerminalSize();
                int centerX = size.getColumns() / 2;
                int centerY = size.getRows() / 2;

                if (!inModeMenu){

                    // Title
                    String title = "DC SNAP";
                    g.putString(centerX - title.length() / 2, centerY - 4, title);

                    String play = "[ PLAY ]";
                    g.putString(centerX - play.length() / 2, centerY, play);

                    String hint = "Press ENTER to play  |  ESC to exit";
                    g.putString(centerX - hint.length() / 2, centerY + 4, hint);

                } else {

                    String title = "CHOOSE GAME MODE";
                    g.putString(centerX - title.length() / 2, centerY - 4, title);

                    String opt1 = "[1] Play vs BOT";
                    String opt2 = "[2] 1 vs 1 (Local)";
                    g.putString(centerX - opt1.length() / 2, centerY - 1, opt1);
                    g.putString(centerX - opt2.length() / 2, centerY + 1, opt2);

                    String hint = "Press 1 or 2 to choose  |  ESC to exit";
                    g.putString(centerX - hint.length() / 2, centerY + 5, hint);
                }

                screen.refresh();

                // wait for key
                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.EOF) {
                    chosenMode = null;
                    running = false;

                } else if (key.getKeyType() == KeyType.Escape) {
                    chosenMode = null;
                    running = false;

                } else if (!inModeMenu && key.getKeyType() == KeyType.Enter) {
                    inModeMenu = true;

                }else if (key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == '1') {
                        chosenMode = GameMode.VS_BOT;
                        running = false;
                    } else if (c == '2') {
                        chosenMode = GameMode.PVP_LOCAL;
                        running = false;
                    }
                }
            }

            return chosenMode;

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
