package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import dcsnap.model.GameMode;

import java.io.IOException;

public class StartScreen {

    public static GameMode show(Screen screen) {
        try {
            boolean running = true;
            boolean inModeMenu = false;
            GameMode chosenMode = null;

            while (running) {
                screen.doResizeIfNecessary();
                screen.clear();
                TextGraphics g = screen.newTextGraphics();

                TerminalSize size = screen.getTerminalSize();
                int width  = size.getColumns();
                int height = size.getRows();
                int centerX = width / 2;
                int centerY = height / 2;

                if (!inModeMenu) {
                    int blockHeight = 3;
                    int startRow = centerY - blockHeight / 2;

                    String title = "DC SNAP";
                    String play  = "[ PLAY ]";
                    String hint  = "Press ENTER to play  |  ESC to exit";

                    g.putString(centerX - title.length() / 2, startRow,     title);
                    g.putString(centerX - play.length()  / 2, startRow + 1, play);
                    g.putString(centerX - hint.length()  / 2, startRow + 2, hint);

                } else {
                    int blockHeight = 4;
                    int startRow = centerY - blockHeight / 2;

                    String title = "CHOOSE GAME MODE";
                    String opt1  = "[1] 1 vs 1 (Local)";
                    String hint  = "Press 1 to choose  |  ESC to exit";

                    g.putString(centerX - title.length() / 2, startRow,     title);
                    g.putString(centerX - opt1.length()  / 2, startRow + 1, opt1);
                    g.putString(centerX - hint.length()  / 2, startRow + 3, hint);
                }

                screen.refresh();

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

                } else if (key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == '1') {
                        chosenMode = GameMode.PVP_LOCAL;
                        running = false;
                    }
                }
            }

            return chosenMode;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void showInstructions(Screen screen) {
        boolean running = true;
        int page = 0;
        final int totalPages = 4;

        while (running) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();
            TerminalSize size = screen.getTerminalSize();

            int width = size.getColumns();
            int height = size.getRows();

            int titleRow = 1;
            String title = "HOW TO PLAY (" + (page + 1) + "/" + totalPages + ")";
            g.putString(Math.max(0, (width - title.length()) / 2), titleRow, title);

            int y = titleRow + 2;
            int x = 4;
        }
    }
}
