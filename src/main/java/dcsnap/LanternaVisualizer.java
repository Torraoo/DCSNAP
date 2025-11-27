package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;

public class LanternaVisualizer implements GameVisualizer {

    private Screen screen;

    @Override
    public void init() throws IOException {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setInitialTerminalSize(new TerminalSize(80, 24));
        screen = factory.createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);
    }

    @Override
    public void render(Game game) {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();

        // Example cards
        drawCard(g, 2, 2, "Wonder Woman", 8, 4);
        drawCard(g, 25, 2, "Green Lantern", 7, 3);
        drawCard(g, 48, 2, "Spider-Man", 3, 2);

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserAction pollInput(Game game) {
        return null; // no input for now
    }

    @Override
    public void close() throws IOException {
        if (screen != null) screen.stopScreen();
    }

    private void drawCard(TextGraphics g, int x, int y, String name, int power, int cost) {
        int width = 10; // inner card width

        String topBottom = "+" + "-".repeat(width) + "+";
        String emptyLine = "|" + " ".repeat(width) + "|";

        // --- Split name into two centered word lines ---
        String[] nameLines = splitIntoTwoLines(name, width);

        String line1 = "|" + center(nameLines[0], width) + "|";
        String line2 = "|" + center(nameLines[1], width) + "|";

        // --- Stats centered ---
        String stats = "P:" + power + " C:" + cost;
        String statsLine = "|" + center(stats, width) + "|";

        // ----- DRAW -----
        int row = y;

        g.putString(x, row++, topBottom);
        g.putString(x, row++, line1);
        g.putString(x, row++, line2);
        g.putString(x, row++, emptyLine);
        g.putString(x, row++, statsLine);
        g.putString(x, row,   topBottom);
    }

    /**
     * Splits a name into 2 centered word lines.
     * Example:
     *
     *  "Wonder Woman"  →  ["Wonder", "Woman"]
     *  "Green Lantern" →  ["Green", "Lantern"]
     *  "Hulk"          →  ["Hulk", ""]
     */
    private String[] splitIntoTwoLines(String name, int width) {
        String[] result = new String[2];

        String[] words = name.split(" ");

        if (words.length == 1) {
            // only one word → line1=word, line2 empty
            result[0] = words[0];
            result[1] = "";
            return result;
        }

        // multiple words → first goes to line1, last goes to line2
        // (Marvel Snap–style stacking)
        result[0] = words[0];
        result[1] = words[1];

        return result;
    }

    /** Centers a string inside a field of given width */
    private String center(String s, int width) {
        if (s.length() >= width) return s.substring(0, width);

        int left = (width - s.length()) / 2;
        int right = width - s.length() - left;

        return " ".repeat(left) + s + " ".repeat(right);
    }
}
