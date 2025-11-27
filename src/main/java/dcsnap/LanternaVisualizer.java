package dcsnap;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.util.List;

public class LanternaVisualizer implements GameVisualizer {

    private Screen screen;
    private int selectedHandIndex = 0;
    private int selectedLocationIndex = 0;

    @Override
    public void init() throws IOException {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        // more vertical feeling
        factory.setInitialTerminalSize(new TerminalSize(90, 40));
        screen = factory.createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);
    }

    @Override
    public void render(Game game) {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();

        TurnManager tm = game.getTurnManager();
        Player current = tm.getCurrentPlayer();

        String header = "Round: " + tm.getRoundNumber() + " | Vez de: " + current.getName() + " | Energy: " + current.getCurrentenergy() + "/" + current.getMaxenergy();
        g.putString(0, 0, header.substring(0, Math.min(header.length(), width)));

        drawBoard(g, game, 2);

        drawHand(g, current, 25, width);

        String help = "[←/→] carta   [↑/↓] lane   [ENTER] jogar   [E] end turn   [Q] quit";
        g.putString(0, size.getRows() - 1, help.substring(0, Math.min(help.length(), width)));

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

            if (key.getKeyType() == KeyType.EOF) return UserAction.quit();

            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();
                if (c == 'q' || c == 'Q') {
                    return UserAction.quit();
                }
                if (c == 'e' || c == 'E') {
                    return UserAction.endTurn();
                }
            }

            Player current = game.getTurnManager().getCurrentPlayer();
            List<Card> hand = current.getHand();

            switch (key.getKeyType()) {

                case ArrowLeft:
                    if (!hand.isEmpty())
                        selectedHandIndex = (selectedHandIndex - 1 + hand.size()) % hand.size();
                    break;

                case ArrowRight:
                    if (!hand.isEmpty())
                        selectedHandIndex = (selectedHandIndex + 1) % hand.size();
                    break;

                case ArrowUp:
                    selectedLocationIndex = (selectedLocationIndex + 2) % 3; // 0→2, 1→0, 2→1
                    break;

                case ArrowDown:
                    selectedLocationIndex = (selectedLocationIndex + 1) % 3; // ciclo 0→1→2→0
                    break;

                case Enter:
                    if (!hand.isEmpty()) {
                        if (selectedHandIndex >= hand.size())
                            selectedHandIndex = hand.size() - 1;
                        return UserAction.playCard(selectedHandIndex, selectedLocationIndex);
                    }
                    break;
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
