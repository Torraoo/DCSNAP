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

    private String shorten(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 3) + "...";
    }

    private void drawBoard(TextGraphics g, Game game, int startRow) {
        Board board = game.getBoard();
        List<Location> locations = board.getLocations();

        int colWidth = 30;
        int x = 0;
        int row = startRow;

        for (int i = 0; i < 3; i++) {

            Location loc = locations.get(i);

            String title = "[" + loc.getName().toUpperCase() + "]";
            if (i == selectedLocationIndex)
                title = ">" + title + "<";

            g.putString(x, row, title);

            int y = row + 2;

            // Player 1
            g.putString(x, y++, "P1:");
            for (Card c : loc.getCards(game.getPlayer1())) {
                String text = "- " + c.getName() + " (P:" + c.getPower() + " C:" + c.getCost() + ")";
                g.putString(x, y++, shorten(text, colWidth));
            }

            y++; // espaço

            // Player 2
            g.putString(x, y++, "P2:");
            for (Card c : loc.getCards(game.getPlayer2())) {
                String text = "- " + c.getName() + " (P:" + c.getPower() + " C:" + c.getCost() + ")";
                g.putString(x, y++, shorten(text, colWidth));
            }

            x += colWidth;
        }
    }

    private void drawHand(TextGraphics g, Player player, int row, int screenWidth) {
        List<Card> hand = player.getHand();

        g.putString(0, row, "HAND:");

        int x = 0;
        int cardWidth = 22;

        for (int i = 0; i < hand.size(); i++) {
            Card c = hand.get(i);
            boolean selected = (i == selectedHandIndex);

            String header = selected ? "[* " + i + " *]" : "[ " + i + " ]";
            g.putString(x, row + 1, header);

            g.putString(x, row + 2, shorten(c.getName(), cardWidth));
            g.putString(x, row + 3,
                    "P:" + c.getPower() + "  C:" + c.getCost()
            );

            x += cardWidth;
            if (x + cardWidth > screenWidth) {
                x = 0;
                row += 5;
            }
        }
    }
}
