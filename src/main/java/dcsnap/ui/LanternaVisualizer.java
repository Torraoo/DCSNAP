package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import dcsnap.input.UserAction;
import dcsnap.model.*;

import java.io.IOException;
import java.util.List;

public class LanternaVisualizer implements GameVisualizer {

    private final Screen screen;

    private int selectedLocationIndex = 0;
    private int selectedHandIndex = 0;

    private static final int CARD_WIDTH = 18;
    private static final int CARD_HEIGHT = 5;
    private static final int CARD_SPACING = 3;

    private static final int BOARD_CARD_WIDTH = 14;
    private static final int BOARD_CARD_HEIGHT = 4;
    private static final int BOARD_CARD_SPACING = 2;

    private boolean inspecting = false;
    private Card inspectedCard = null;

    public LanternaVisualizer(Screen screen) {
        this.screen = screen;
    }

    // ---------------------------------------------------------
    // INIT
    // ---------------------------------------------------------

    @Override
    public void init() throws Exception {
        screen.setCursorPosition(null);
        screen.clear();
    }

    // ---------------------------------------------------------
    // RENDER
    // ---------------------------------------------------------

    @Override
    public void render(Game game) {
        screen.doResizeIfNecessary();
        screen.clear();
        TextGraphics g = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();
        int rows  = size.getRows();

        TurnManager tm = game.getTurnManager();
        Player current = tm.getCurrentPlayer();

        int headerRow = 1;
        int helpRow   = rows - 1;
        int handRow   = rows - 10;
        int energyRow = handRow + CARD_HEIGHT + 2;

        // HEADER
        String header = "Round " + tm.getRoundNumber()
                + "  |  Current player: " + current.getName();
        g.putString(Math.max(0, (width - header.length()) / 2), headerRow, header);

        // BOARD LIMITS
        int boardTop    = headerRow + 2;
        int boardBottom = handRow - 2;

        int margin = 2;
        int availableWidth = width - 2 * margin;
        int colWidth = availableWidth / 3;
        int minColWidth = 2 * BOARD_CARD_WIDTH + BOARD_CARD_SPACING;
        if (colWidth < minColWidth) colWidth = minColWidth;

        int xStart = margin + (availableWidth - colWidth * 3) / 2;
        if (xStart < 0) xStart = 0;

        drawBoard(g, game, boardTop, boardBottom, colWidth, xStart);

        drawHand(g, current, handRow, width);

        String elixir = "Energy: " + current.getCurrentenergy() + " / " + current.getMaxenergy();
        g.putString(Math.max(0, (width - elixir.length()) / 2), energyRow, elixir);

        String help = "[←/→] Location   [↑/↓] Card   [ENTER] Play   [I] Inspect   [E] End Turn   [S] Surrender";
        g.putString(0, helpRow, help.substring(0, Math.min(help.length(), width)));

        if (inspecting && inspectedCard != null) {
            drawInspectPopup(g, inspectedCard);
        }

        try { screen.refresh(); }
        catch (IOException e) { throw new RuntimeException(e); }
    }

    // ---------------------------------------------------------
    // INPUT HANDLING
    // ---------------------------------------------------------

    @Override
    public UserAction pollInput(Game game) {
        try {
            KeyStroke key = screen.readInput();
            if (key == null) return null;

            if (key.getKeyType() == KeyType.EOF)
                return UserAction.surrender();

            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();

                if (c == 'i' || c == 'I') {
                    Player current = game.getTurnManager().getCurrentPlayer();
                    List<Card> hand = current.getHand();

                    if (hand.isEmpty()) {
                        inspecting = false;
                        inspectedCard = null;
                    } else {
                        if (selectedHandIndex >= hand.size())
                            selectedHandIndex = hand.size() - 1;

                        Card selected = hand.get(selectedHandIndex);

                        if (inspecting && inspectedCard == selected) {
                            inspecting = false;
                            inspectedCard = null;
                        } else {
                            inspecting = true;
                            inspectedCard = selected;
                        }
                    }
                    return null;
                }

                if (c == 's' || c == 'S') return UserAction.surrender();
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
                case Enter:
                    Player current = game.getTurnManager().getCurrentPlayer();
                    List<Card> hand = current.getHand();
                    if (!hand.isEmpty()) {
                        if (selectedHandIndex >= hand.size())
                            selectedHandIndex = hand.size() - 1;
                        return UserAction.playCard(selectedHandIndex, selectedLocationIndex);
                    }
                    return null;
            }

            return null;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ---------------------------------------------------------
    // MOVEMENT
    // ---------------------------------------------------------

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

        if (hand.isEmpty()) {
            selectedHandIndex = 0;
            return;
        }

        int newIndex = selectedHandIndex + delta;
        if (newIndex < 0) newIndex = 0;
        if (newIndex >= hand.size()) newIndex = hand.size() - 1;

        selectedHandIndex = newIndex;
    }

    @Override
    public void resetSelectionForCurrentPlayer(Game game) {
        selectedLocationIndex = 0;
        selectedHandIndex = 0;
    }

    @Override public void close() throws Exception {}

    // ---------------------------------------------------------
    // DRAWING METHODS
    // ---------------------------------------------------------

    private String shorten(String s, int max) {
        if (s.length() <= max) return s;
        return s.substring(0, max - 3) + "...";
    }

    private String center(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        int total = width - text.length();
        int left = total / 2;
        return " ".repeat(left) + text + " ".repeat(total - left);
    }

    private void drawBoard(TextGraphics g, Game game, int boardTop, int boardBottom, int colWidth, int xStart) {

        Board board = game.getBoard();
        List<Location> locations = board.getLocations();

        Player current = game.getTurnManager().getCurrentPlayer();
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        int totalHeight = boardBottom - boardTop + 1;

        int locNameRow      = boardTop + totalHeight / 2;
        int p2PowerRow      = locNameRow - 1;
        int p1PowerRow      = locNameRow + 1;
        int topMarkerRow    = p2PowerRow - 1;
        int bottomMarkerRow = p1PowerRow + 1;

        for (int i = 0; i < 3; i++) {
            Location loc = locations.get(i);
            int colX = xStart + i * colWidth;

            String topMarker = (i == selectedLocationIndex && current == p2) ? "^" : " ";
            String bottomMarker = (i == selectedLocationIndex && current == p1) ? "v" : " ";

            int p2Near = topMarkerRow - BOARD_CARD_HEIGHT - 1;
            int p1Near = bottomMarkerRow + 1;

            drawBoardCardsInGrid(g, loc.getCards(p2), colX, p2Near, colWidth, true);

            g.putString(colX + (colWidth - topMarker.length()) / 2, topMarkerRow, topMarker);

            String p2Power = String.valueOf(loc.getPower(p2));
            g.putString(colX + (colWidth - p2Power.length()) / 2, p2PowerRow, p2Power);

            String name = "[" + loc.getName().toUpperCase() + "]";
            g.putString(colX + (colWidth - name.length()) / 2, locNameRow, name);

            String p1Power = String.valueOf(loc.getPower(p1));
            g.putString(colX + (colWidth - p1Power.length()) / 2, p1PowerRow, p1Power);

            g.putString(colX + (colWidth - bottomMarker.length()) / 2, bottomMarkerRow, bottomMarker);

            drawBoardCardsInGrid(g, loc.getCards(p1), colX, p1Near, colWidth, false);
        }
    }

    private void drawBoardCardsInGrid(TextGraphics g, List<Card> cards,
                                      int colX, int nearRow, int colWidth, boolean upside) {

        if (cards.isEmpty()) return;

        int farRow = upside ? nearRow - BOARD_CARD_HEIGHT - 1
                : nearRow + BOARD_CARD_HEIGHT + 1;

        int neededWidth = 2 * BOARD_CARD_WIDTH + BOARD_CARD_SPACING;
        int offset = Math.max(0, (colWidth - neededWidth) / 2);

        int leftX  = colX + offset;
        int rightX = leftX + BOARD_CARD_WIDTH + BOARD_CARD_SPACING;

        Card c0 = getCard(cards, 0);
        Card c1 = getCard(cards, 1);
        Card c2 = getCard(cards, 2);
        Card c3 = getCard(cards, 3);

        if (c0 != null) drawBoardCard(g, c0, leftX, nearRow);
        if (c1 != null) drawBoardCard(g, c1, rightX, nearRow);
        if (c2 != null) drawBoardCard(g, c2, leftX, farRow);
        if (c3 != null) drawBoardCard(g, c3, rightX, farRow);
    }

    private Card getCard(List<Card> cards, int reversedIndex) {
        int i = cards.size() - 1 - reversedIndex;
        return (i >= 0) ? cards.get(i) : null;
    }

    private void drawBoardCard(TextGraphics g, Card c, int x, int y) {
        String top = "+" + "-".repeat(BOARD_CARD_WIDTH - 2) + "+";
        String bottom = top;

        g.putString(x, y, top);
        g.putString(x, y + 1, "|" + center(shorten(c.getName(), BOARD_CARD_WIDTH - 2), BOARD_CARD_WIDTH - 2) + "|");
        drawColoredStatsSmall(g, c, x, y + 2);
        g.putString(x, y + 3, bottom);
    }

    private void drawColoredStatsSmall(TextGraphics g, Card c, int x, int y) {
        String cost = "C:" + c.getCost();
        String pow  = "P:" + c.getPower();

        TextColor costColor = getCostColor(c);
        TextColor powColor  = getPowerColor(c);

        int inside = BOARD_CARD_WIDTH - 2;
        int spacing = 1;
        int blanks = inside - (cost.length() + spacing + pow.length());

        g.putString(x, y, "|");
        int cursor = x + 1;

        g.setForegroundColor(costColor);
        g.putString(cursor, y, cost);
        cursor += cost.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, " ");
        cursor++;

        g.setForegroundColor(powColor);
        g.putString(cursor, y, pow);
        cursor += pow.length();

        if (blanks > 0) {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(cursor, y, " ".repeat(blanks));
        }

        g.putString(x + BOARD_CARD_WIDTH - 1, y, "|");
    }

    private void drawHand(TextGraphics g, Player player, int row, int screenWidth) {
        List<Card> hand = player.getHand();

        String title = "HAND (" + player.getName() + ")";
        g.putString((screenWidth - title.length()) / 2, row, title);

        if (hand.isEmpty()) {
            g.putString((screenWidth - 10) / 2, row + 2, "[no cards]");
            return;
        }

        int n = hand.size();
        int totalWidth = n * CARD_WIDTH + (n - 1) * CARD_SPACING;

        int xStart = Math.max(0, (screenWidth - totalWidth) / 2);
        int yStart = row + 1;

        for (int line = 0; line < CARD_HEIGHT; line++) {
            for (int i = 0; i < n; i++) {
                Card c = hand.get(i);
                boolean selected = (i == selectedHandIndex);

                int x = xStart + i * (CARD_WIDTH + CARD_SPACING);

                if (line == 2) {
                    drawColoredStatsLine(g, c, x, yStart + line);
                } else {
                    g.putString(x, yStart + line, renderCardLine(c, line, selected));
                }
            }
        }
    }

    private void drawInspectPopup(TextGraphics g, Card card) {
        TerminalSize size = screen.getTerminalSize();

        int w = 40, h = 9;
        int x = (size.getColumns() - w) / 2;
        int y = (size.getRows() - h) / 2;

        for (int r = 0; r < h; r++)
            g.putString(x, y + r, " ".repeat(w));

        g.putString(x, y, "-".repeat(w));
        g.putString(x, y + h - 1, "-".repeat(w));
        for (int r = 0; r < h; r++) {
            g.putString(x, y + r, "|");
            g.putString(x + w - 1, y + r, "|");
        }

        g.putString(x + 2, y + 1, shorten(card.getName(), w - 4));
        g.putString(x + 2, y + 3, "Cost: " + card.getCost() + "   Power: " + card.getPower());

        String desc = (card.getDescription() == null) ? "No ability" : card.getDescription();
        desc = shorten(desc, w - 4);
        g.putString(x + 2, y + 5, desc);

        g.putString(x + 2, y + h - 2, "[I] close");
    }

    private void drawColoredStatsLine(TextGraphics g, Card c, int x, int y) {
        String left = "|";
        String right = "|";

        String cost = "C:" + c.getCost();
        String pow  = "P:" + c.getPower();

        String spacing = "   ";

        int inside = CARD_WIDTH - 2;
        int used = cost.length() + spacing.length() + pow.length();
        int blanks = Math.max(0, inside - used);

        g.putString(x, y, left);
        int cursor = x + 1;

        g.setForegroundColor(getCostColor(c));
        g.putString(cursor, y, cost);
        cursor += cost.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, spacing);
        cursor += spacing.length();

        g.setForegroundColor(getPowerColor(c));
        g.putString(cursor, y, pow);
        cursor += pow.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, " ".repeat(blanks));
        cursor += blanks;

        g.putString(cursor, y, right);
    }

    private String renderCardLine(Card c, int lineIdx, boolean sel) {
        String border = sel ? "=" : "-";
        String tb = "+" + border.repeat(CARD_WIDTH - 2) + "+";

        switch (lineIdx) {
            case 0: return tb;
            case 1: return "|" + center(shorten(c.getName(), CARD_WIDTH - 2), CARD_WIDTH - 2) + "|";
            case 2: return "|" + " ".repeat(CARD_WIDTH - 2) + "|"; // stats overwritten elsewhere
            case 3:
                String desc = c.getDescription();
                if (desc == null || desc.isEmpty()) desc = "No ability";
                return "|" + shorten(desc, CARD_WIDTH - 2) + " ".repeat(Math.max(0,
                        CARD_WIDTH - 2 - shorten(desc, CARD_WIDTH - 2).length())) + "|";
            case 4: return tb;
        }
        return " ".repeat(CARD_WIDTH);
    }

    @Override
    public void showTurnScreen(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        String msg = "TURN " + game.getTurnManager().getCurrentPlayer().getName().toUpperCase();
        String prompt = "Press any key to show the board";

        int cx = size.getColumns() / 2;
        int cy = size.getRows() / 2;

        g.putString(cx - msg.length() / 2, cy - 1, msg);
        g.putString(cx - prompt.length() / 2, cy + 1, prompt);

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showGameOver(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        Player winner = game.getWinner();
        String title = (winner == null) ? "DRAW!" : winner.getName() + " WIN!";

        int cx = size.getColumns() / 2;
        int cy = size.getRows() / 2;

        g.putString(cx - title.length() / 2, cy - 1, title);
        g.putString(cx - 15, cy + 3, "Press a key to exit");

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showSurrenderWin(Player winner) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        String title = winner.getName() + " WIN!";
        String sub    = "Opponent surrendered.";
        String prompt = "Press a key to return to menu";

        int cx = size.getColumns() / 2;
        int cy = size.getRows() / 2;

        g.putString(cx - title.length() / 2, cy - 1, title);
        g.putString(cx - sub.length() / 2, cy + 1, sub);
        g.putString(cx - prompt.length() / 2, cy + 3, prompt);

        screen.refresh();
        screen.readInput();
    }

    private TextColor getCostColor(Card c) {
        if (c.getCost() > c.getBaseCost()) return TextColor.ANSI.RED;
        if (c.getCost() < c.getBaseCost()) return TextColor.ANSI.GREEN;
        return TextColor.ANSI.WHITE;
    }

    private TextColor getPowerColor(Card c) {
        if (c.getPower() > c.getBasePower()) return TextColor.ANSI.GREEN;
        if (c.getPower() < c.getBasePower()) return TextColor.ANSI.RED;
        return TextColor.ANSI.WHITE;
    }
}
