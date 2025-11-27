package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
-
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

        // Exemplo: desenhar 3 cartas “fake” só para ver o layout
        drawCard(g, 2, 2, "Iron Man", 5, 5);
        drawCard(g, 25, 2, "Hulk", 12, 6);
        drawCard(g, 48, 2, "Spider-Man", 3, 2);

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Por agora ainda não tratamos input – mais tarde ligamos isto a UserAction
    @Override
    public UserAction pollInput(Game game) {
        return null;
    }

    @Override
    public void close() throws IOException {
        if (screen != null) {
            screen.stopScreen();
        }
    }

    /**
     * Desenha uma carta simples em ASCII:
     *
     * +----------------+
     * | Iron Man       |
     * | P: 5      C: 5 |
     * +----------------+
     */
    private void drawCard(TextGraphics g, int x, int y, String name, int power, int cost) {
        int width = 18;  // largura total da carta
        int innerWidth = width - 2;

        String topBottom = "+" + "-".repeat(innerWidth) + "+";

        // cortar o nome se for demasiado grande
        String trimmedName = name;
        if (trimmedName.length() > innerWidth) {
            trimmedName = trimmedName.substring(0, innerWidth);
        }

        String nameLine = "|" + padRight(trimmedName, innerWidth) + "|";

        String stats = "P:" + power + "  C:" + cost;
        String statsLine = "|" + padRight(stats, innerWidth) + "|";

        g.putString(x, y, topBottom);
        g.putString(x, y + 1, nameLine);
        g.putString(x, y + 2, statsLine);
        g.putString(x, y + 3, topBottom);
    }

    private String padRight(String s, int size) {
        if (s.length() >= size) return s;
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < size) sb.append(' ');
        return sb.toString();
    }
}
