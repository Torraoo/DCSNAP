package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;

public class LanternaVisualizer implements GameVisualizer {

    private Screen screen;

    @Override
    public void init() throws IOException {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        // more vertical feeling
        factory.setInitialTerminalSize(new TerminalSize(40, 40));
        screen = factory.createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);
    }

    @Override
    public void render(Game game) {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();

        // Example cards just to see the layout
        drawCard(g, 2,  2, "Wonder Woman", 8, 4);
        drawCard(g, 18, 2, "Green Lantern", 7, 3);
        drawCard(g, 34, 2, "Batman", 6, 2);

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserAction pollInput(Game game) {
        try {
            KeyStroke key = screen.pollInput();
            if (key == null) return null;

            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();
                if (c == 'q' || c == 'Q') {
                    return UserAction.quit();
                }
            }
            if (key.getKeyType() == KeyType.EOF) {
                return UserAction.quit();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void close() throws IOException {
        if (screen != null) {
            screen.stopScreen();
        }
    }

    private void drawCard(TextGraphics g, int x, int y, String name, int power, int cost) {
        int width = 10; // inner width

        String topBottom = "+" + "-".repeat(width) + "+";
        String emptyLine = "|" + " ".repeat(width) + "|";

        // stats on top
        String stats = "P:" + power + " C:" + cost;
        String statsLine = "|" + center(stats, width) + "|";

        // name split in up to 2 words
        String[] nameLines = splitName(name);
        String line1 = "|" + center(nameLines[0], width) + "|";
        String line2 = "|" + center(nameLines[1], width) + "|";

        int row = y;
        g.putString(x, row++, topBottom);
        g.putString(x, row++, statsLine);
        g.putString(x, row++, emptyLine);
        g.putString(x, row++, line1);
        g.putString(x, row++, line2);
        g.putString(x, row,   topBottom);
    }

    private String[] splitName(String name) {
        String[] words = name.split(" ");
        if (words.length == 1) {
            return new String[]{words[0], ""};
        }
        return new String[]{words[0], words[1]};
    }

    private String center(String s, int width) {
        if (s.length() >= width) return s.substring(0, width);
        int left = (width - s.length()) / 2;
        int right = width - s.length() - left;
        return " ".repeat(left) + s + " ".repeat(right);
    }
}
