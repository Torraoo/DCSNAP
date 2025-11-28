package dcsnap.ui;
import dcsnap.model.Card;
import dcsnap.input.UserAction;
import dcsnap.model.*;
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

    private int selectedLocationIndex = 0;
    private int selectedHandIndex = 0;

    @Override
    public void init() throws Exception {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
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
        int rows  = size.getRows();

        TurnManager tm = game.getTurnManager();
        Player current = tm.getCurrentPlayer();

        String header = "Round " + tm.getRoundNumber()
                + "  |  Current player: " + current.getName();
        g.putString(Math.max(0, (width - header.length()) / 2), 1, header);

        int boardHeight = 14;
        int boardTop = rows / 2 - boardHeight / 2;
        if (boardTop < 3) boardTop = 3;

        drawBoard(g, game, boardTop);

        int handRow = boardTop + boardHeight + 1;
        if (handRow + 6 > rows - 1) handRow = rows - 8;
        drawHand(g, current, handRow, width);

        String elixir = "Elixir: " + current.getCurrentenergy() + " / " + current.getMaxenergy();
        g.putString(Math.max(0, (width - elixir.length()) / 2), handRow + 5, elixir);

        String help = "[←/→] location   [↑/↓] card   [ENTER] play   [E] end turn   [Q] quit";
        g.putString(0, rows - 1, help.substring(0, Math.min(help.length(), width)));

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserAction pollInput(Game game) {
        try {
            KeyStroke key = screen.readInput();
            if (key == null) return null;

            if (key.getKeyType() == KeyType.EOF)
                return UserAction.quit();

            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();
                if (c == 'q' || c == 'Q') return UserAction.quit();
                if (c == 'e' || c == 'E') return UserAction.endTurn();
            }

            switch (key.getKeyType()) {
                case ArrowLeft:
                    return UserAction.navigateLocation(-1);
                case ArrowRight:
                    return UserAction.navigateLocation(+1);
                case ArrowUp:
                    return UserAction.navigateHand(-1);
                case ArrowDown:
                    return UserAction.navigateHand(+1);
                case Enter: {
                    Player current = game.getTurnManager().getCurrentPlayer();
                    List<Card> hand = current.getHand();
                    if (!hand.isEmpty()) {
                        if (selectedHandIndex >= hand.size()) {
                            selectedHandIndex = hand.size() - 1;
                        }
                        return UserAction.playCard(selectedHandIndex, selectedLocationIndex);
                    }
                    return null;
                }
                default:
                    return null;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws Exception {
        if (screen != null) screen.stopScreen();
    }

    @Override
    public void moveLocation(int delta, Game game) {
        int newIndex = selectedLocationIndex + delta;
        if (newIndex < 0) newIndex = 0;
        if (newIndex > 2) newIndex = 2;
        selectedLocationIndex = newIndex;
    }

    @Override
    public void moveHand(int delta, Game game) {
        Player current = game.getTurnManager().getCurrentPlayer();
        List<Card> hand = current.getHand();
        int size = hand.size();
        if (size == 0) {
            selectedHandIndex = 0;
            return;
        }
        int newIndex = selectedHandIndex + delta;
        if (newIndex < 0) newIndex = 0;
        if (newIndex > size - 1) newIndex = size - 1;
        selectedHandIndex = newIndex;
    }

    @Override
    public void resetSelectionForCurrentPlayer(Game game) {
        selectedLocationIndex = 0;
        Player current = game.getTurnManager().getCurrentPlayer();
        int size = current.getHand().size();
        selectedHandIndex = (size == 0) ? 0 : 0;
    }

    private String shorten(String s, int max) {
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, max);
        return s.substring(0, max - 3) + "...";
    }

    private void drawBoard(TextGraphics g, Game game, int startRow) {
        Board board = game.getBoard();
        List<Location> locations = board.getLocations();

        Player current = game.getTurnManager().getCurrentPlayer();
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        int colWidth = 26;
        int xStart = 4;
        int rowTop = startRow;

        for (int i = 0; i < 3; i++) {
            Location loc = locations.get(i);
            int x = xStart + i * colWidth;

            String topMarker = " ";
            String bottomMarker = " ";

            if (i == selectedLocationIndex) {
                if (current.equals(p2)) topMarker = "^";
                if (current.equals(p1)) bottomMarker = "v";
            }

            g.putString(x + (colWidth - topMarker.length()) / 2, rowTop, topMarker);

            int row = rowTop + 1;

            g.putString(x, row++, "P2:");
            for (Card c : loc.getCards(p2)) {
                String line = " - " + c.getName() + " (P:" + c.getPower() + " C:" + c.getCost() + ")";
                g.putString(x, row++, shorten(line, colWidth));
            }

            row++;

            String name = "[" + loc.getName().toUpperCase() + "]";
            g.putString(x + (colWidth - name.length()) / 2, row++, name);

            row++;

            g.putString(x, row++, "P1:");
            for (Card c : loc.getCards(p1)) {
                String line = " - " + c.getName() + " (P:" + c.getPower() + " C:" + c.getCost() + ")";
                g.putString(x, row++, shorten(line, colWidth));
            }

            g.putString(x + (colWidth - bottomMarker.length()) / 2, row, bottomMarker);
        }
    }

    private void drawHand(TextGraphics g, Player player, int row, int screenWidth) {
        List<Card> hand = player.getHand();

        String title = "HAND (" + player.getName() + ")";
        g.putString(Math.max(0, (screenWidth - title.length()) / 2), row, title);

        int x = 2;
        int cardWidth = 22;

        for (int i = 0; i < hand.size(); i++) {
            Card c = hand.get(i);
            boolean selected = (i == selectedHandIndex);

            String idxLabel = selected ? "[* " + i + " *]" : "[ " + i + " ]";
            g.putString(x, row + 1, idxLabel);

            g.putString(x, row + 2, shorten(c.getName(), cardWidth));

            String stats = "P:" + c.getPower() + "  C:" + c.getCost();
            g.putString(x, row + 3, stats);

            x += cardWidth;
            if (x + cardWidth > screenWidth) {
                x = 2;
                row += 5;
            }
        }
    }

}
