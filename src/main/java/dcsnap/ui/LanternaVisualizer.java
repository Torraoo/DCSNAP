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

    @Override
    public void init() throws Exception {
        screen.setCursorPosition(null);
        screen.clear();
    }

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

        String header = "Round " + tm.getRoundNumber()
                + "  |  Current player: " + current.getName();
        g.putString(Math.max(0, (width - header.length()) / 2), headerRow, header);

        int boardTop    = headerRow + 2;
        int boardBottom = handRow - 2;

        int margin = 2;
        int availableWidth = width - 2 * margin;
        int colWidth = availableWidth / 3;
        int minColWidth = 2 * BOARD_CARD_WIDTH + BOARD_CARD_SPACING;
        if (colWidth < minColWidth) colWidth = minColWidth;
        int xStart = margin + (availableWidth - colWidth * 3) / 2;
        if (xStart < 0) xStart = 0;

        drawBoard(g, game, boardTop, boardBottom, colWidth, xStart,
                false,
                true);

        drawHand(g, current, handRow, width);

        String elixir = "Energy: " + current.getCurrentenergy() + " / " + current.getMaxenergy();
        g.putString(Math.max(0, (width - elixir.length()) / 2), energyRow, elixir);

        String help = "[←/→] Location   [↑/↓] Card   [ENTER] Play   [I] Inspect   [E] End Turn   [S] Surrender";
        g.putString(0, helpRow, help.substring(0, Math.min(help.length(), width)));

        if (inspecting && inspectedCard != null) {
            drawInspectPopup(g, inspectedCard);
        }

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
                        if (selectedHandIndex >= hand.size()) {
                            selectedHandIndex = hand.size() - 1;
                        }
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
        selectedHandIndex = 0;
    }

    @Override
    public void close() throws Exception {}

    private String shorten(String s, int max) {
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, max);
        return s.substring(0, max - 3) + "...";
    }

    private String padRight(String text, int width) {
        if (text.length() >= width) return text;
        return text + " ".repeat(width - text.length());
    }

    private String center(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        int totalSpaces = width - text.length();
        int left = totalSpaces / 2;
        int right = totalSpaces - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }

    private void drawBoard(TextGraphics g, Game game,
                           int boardTop, int boardBottom,
                           int colWidth, int xStart,
                           boolean useBacks,
                           boolean hideUnrevealedForOpponent) {

        Board board = game.getBoard();
        List<Location> locations = board.getLocations();

        Player current = game.getTurnManager().getCurrentPlayer();
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        int totalHeight = boardBottom - boardTop + 1;
        if (totalHeight < 7) return;

        int locNameRow      = boardTop + totalHeight / 2;
        int p2PowerRow      = locNameRow - 1;
        int p1PowerRow      = locNameRow + 1;
        int topMarkerRow    = p2PowerRow - 1;
        int bottomMarkerRow = p1PowerRow + 1;

        for (int i = 0; i < 3; i++) {
            Location loc = locations.get(i);
            int colX = xStart + i * colWidth;

            String topMarker = " ";
            String bottomMarker = " ";

            if (!useBacks && i == selectedLocationIndex) {
                if (current.equals(p2)) topMarker = "^";
                if (current.equals(p1)) bottomMarker = "v";
            }

            int p2NearRow = topMarkerRow - BOARD_CARD_HEIGHT - 1;
            int p1NearRow = bottomMarkerRow + 1;

            List<Card> p2Cards = loc.getCards(p2);
            drawBoardCardsInGrid(g, game, p2Cards, colX, p2NearRow, colWidth, true,
                    useBacks, hideUnrevealedForOpponent);

            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(colX + (colWidth - topMarker.length()) / 2, topMarkerRow, topMarker);

            int p1Power = loc.getPower(p1);
            int p2Power = loc.getPower(p2);

            String p2PowerStr = String.valueOf(p2Power);
            String name = "[" + loc.getName().toUpperCase() + "]";
            String p1PowerStr = String.valueOf(p1Power);

            TextColor p1Color = TextColor.ANSI.WHITE;
            TextColor p2Color = TextColor.ANSI.WHITE;

            if (p1Power > p2Power) {
                p1Color = TextColor.ANSI.YELLOW;
            } else if (p2Power > p1Power) {
                p2Color = TextColor.ANSI.YELLOW;
            }

            g.setForegroundColor(p2Color);
            g.putString(colX + (colWidth - p2PowerStr.length()) / 2, p2PowerRow, p2PowerStr);

            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(colX + (colWidth - name.length()) / 2, locNameRow, name);

            g.setForegroundColor(p1Color);
            g.putString(colX + (colWidth - p1PowerStr.length()) / 2, p1PowerRow, p1PowerStr);

            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(colX + (colWidth - bottomMarker.length()) / 2, bottomMarkerRow, bottomMarker);

            List<Card> p1Cards = loc.getCards(p1);
            drawBoardCardsInGrid(g, game, p1Cards, colX, p1NearRow, colWidth, false,
                    useBacks, hideUnrevealedForOpponent);
        }
    }


    private Card getAt(List<Card> cards, int index) {
        if (index < 0 || index >= cards.size()) return null;
        return cards.get(index);
    }

    private void drawBoardCardsInGrid(TextGraphics g, Game game, List<Card> cards,
                                      int colX, int nearRow, int colWidth,
                                      boolean upside,
                                      boolean useBacks,
                                      boolean hideUnrevealedForOpponent) {

        if (cards.isEmpty()) return;

        int farRow = upside ? nearRow - BOARD_CARD_HEIGHT - 1
                : nearRow + BOARD_CARD_HEIGHT + 1;

        int neededWidth = 2 * BOARD_CARD_WIDTH + BOARD_CARD_SPACING;
        int offset = 0;
        if (colWidth > neededWidth) {
            offset = (colWidth - neededWidth) / 2;
        }

        int leftX  = colX + offset;
        int rightX = leftX + BOARD_CARD_WIDTH + BOARD_CARD_SPACING;

        Card c0 = getAt(cards, 0);
        Card c1 = getAt(cards, 1);
        Card c2 = getAt(cards, 2);
        Card c3 = getAt(cards, 3);

        if (c0 != null) drawBoardCard(g, game, c0, leftX,  nearRow, useBacks, hideUnrevealedForOpponent);
        if (c1 != null) drawBoardCard(g, game, c1, rightX, nearRow, useBacks, hideUnrevealedForOpponent);
        if (c2 != null) drawBoardCard(g, game, c2, leftX,  farRow,  useBacks, hideUnrevealedForOpponent);
        if (c3 != null) drawBoardCard(g, game, c3, rightX, farRow,  useBacks, hideUnrevealedForOpponent);
    }

    private void drawBoardCard(TextGraphics g, Game game, Card c, int x, int y,
                               boolean useBacks,
                               boolean hideUnrevealedForOpponent) {

        if (hideUnrevealedForOpponent && !c.isRevealed()) {
            Player owner   = game.getOwnerof(c);
            Player current = game.getTurnManager().getCurrentPlayer();
            if (owner != null && owner != current) {
                return;
            }
        }

        boolean showBack = useBacks && !c.isRevealed();

        if (showBack) {
            drawBoardCardBack(g, x, y);
        } else {
            drawBoardCardFace(g, c, x, y);
        }
    }

    private void drawBoardCardFace(TextGraphics g, Card c, int x, int y) {
        String top = "+" + "-".repeat(BOARD_CARD_WIDTH - 2) + "+";
        String bottom = top;

        String name = shorten(c.getName(), BOARD_CARD_WIDTH - 2);
        String lineName = "|" + center(name, BOARD_CARD_WIDTH - 2) + "|";

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(x, y, top);
        g.putString(x, y + 1, lineName);

        drawColoredStatsLineSmall(g, c, x, y + 2);

        g.putString(x, y + 3, bottom);
    }

    private void drawBoardCardBack(TextGraphics g, int x, int y) {
        String top = "+" + "-".repeat(BOARD_CARD_WIDTH - 2) + "+";
        String bottom = top;

        String text = "DC SNAP";
        String line = "|" + center(text, BOARD_CARD_WIDTH - 2) + "|";
        String empty = "|" + " ".repeat(BOARD_CARD_WIDTH - 2) + "|";

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(x, y, top);
        g.putString(x, y + 1, line);
        g.putString(x, y + 2, empty);
        g.putString(x, y + 3, bottom);
    }

    private void drawColoredStatsLineSmall(TextGraphics g, Card c, int x, int y) {
        String left = "|";
        String right = "|";

        String cost = "C:" + c.getCost();
        String pow  = "P:" + c.getPower();

        TextColor costColor = getCostColor(c);
        TextColor powColor  = getPowerColor(c);

        int insideWidth = BOARD_CARD_WIDTH - 2;
        String spacing = " ";
        int blanks = insideWidth - (cost.length() + spacing.length() + pow.length());

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(x, y, left);

        int cursor = x + 1;

        g.setForegroundColor(costColor);
        g.putString(cursor, y, cost);
        cursor += cost.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, spacing);
        cursor += spacing.length();

        g.setForegroundColor(powColor);
        g.putString(cursor, y, pow);
        cursor += pow.length();

        if (blanks > 0) {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(cursor, y, " ".repeat(blanks));
            cursor += blanks;
        }

        g.putString(cursor, y, right);
    }

    // ---------- mão e inspect ----------

    private void drawHand(TextGraphics g, Player player, int row, int screenWidth) {
        List<Card> hand = player.getHand();

        String title = "HAND (" + player.getName() + ")";
        g.putString(Math.max(0, (screenWidth - title.length()) / 2), row, title);

        if (hand.isEmpty()) {
            String empty = "[no cards]";
            g.putString(Math.max(0, (screenWidth - empty.length()) / 2), row + 2, empty);
            return;
        }

        int n = hand.size();

        int totalWidth = n * CARD_WIDTH + (n - 1) * CARD_SPACING;
        if (totalWidth > screenWidth) {
            totalWidth = screenWidth;
        }

        int xStart = Math.max(0, (screenWidth - totalWidth) / 2);
        int yStart = row + 1;

        for (int lineIdx = 0; lineIdx < CARD_HEIGHT; lineIdx++) {
            for (int i = 0; i < n; i++) {
                Card c = hand.get(i);
                boolean selected = (i == selectedHandIndex);

                int x = xStart + i * (CARD_WIDTH + CARD_SPACING);

                if (lineIdx == 2) {
                    drawColoredStatsLine(g, c, x, yStart + lineIdx);
                    continue;
                }

                String line = renderCardLine(c, lineIdx, selected);

                if (x < screenWidth) {
                    if (line.length() > screenWidth - x) {
                        line = line.substring(0, screenWidth - x);
                    }
                    g.putString(x, yStart + lineIdx, line);
                }
            }
        }
    }

    private void drawInspectPopup(TextGraphics g, Card card) {
        TerminalSize size = screen.getTerminalSize();

        int boxWidth = 60;
        int boxHeight = 14;

        int x = (size.getColumns() - boxWidth) / 2;
        int y = (size.getRows() - boxHeight) / 2;

        for (int row = 0; row < boxHeight; row++) {
            for (int col = 0; col < boxWidth; col++) {
                g.putString(x + col, y + row, " ");
            }
        }

        for (int col = 0; col < boxWidth; col++) {
            g.putString(x + col, y, "-");
            g.putString(x + col, y + boxHeight - 1, "-");
        }
        for (int row = 0; row < boxHeight; row++) {
            g.putString(x, y + row, "|");
            g.putString(x + boxWidth - 1, y + row, "|");
        }

        String name = card.getName();
        g.putString(x + 2, y + 1, shorten(name, boxWidth - 4));

        String stats = "Cost: " + card.getCost() + "   Power: " + card.getPower();
        g.putString(x + 2, y + 3, shorten(stats, boxWidth - 4));

        String desc = card.getDescription();
        if (desc == null || desc.isEmpty())
            desc = "No ability";

        int maxLineLen = boxWidth - 4;
        int currentY = y + 5;

        while (!desc.isEmpty() && currentY < y + boxHeight - 3) {
            int len = Math.min(maxLineLen, desc.length());
            String line = desc.substring(0, len);
            desc = desc.substring(len);
            g.putString(x + 2, currentY, line);
            currentY++;
        }

        String hint = "[I] close";
        g.putString(x + 2, y + boxHeight - 2, hint);
    }

    private void drawColoredStatsLine(TextGraphics g, Card c, int x, int y) {
        String leftBorder  = "|";
        String rightBorder = "|";

        String costStr  = "C:" + c.getCost();
        String powerStr = "P:" + c.getPower();

        String spacing = "   ";

        TextColor costColor  = getCostColor(c);
        TextColor powerColor = getPowerColor(c);

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(x, y, leftBorder);

        int cursor = x + 1;

        int maxInside = CARD_WIDTH - 2;
        int used = costStr.length() + spacing.length() + powerStr.length();
        int blanks = Math.max(0, maxInside - used);

        g.setForegroundColor(costColor);
        g.putString(cursor, y, costStr);
        cursor += costStr.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, spacing);
        cursor += spacing.length();

        g.setForegroundColor(powerColor);
        g.putString(cursor, y, powerStr);
        cursor += powerStr.length();

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(cursor, y, " ".repeat(blanks));
        cursor += blanks;

        g.putString(cursor, y, rightBorder);
    }

    private String renderCardLine(Card c, int lineIdx, boolean selected) {
        String borderChar = selected ? "=" : "-";
        String topBottom = "+" + borderChar.repeat(CARD_WIDTH - 2) + "+";

        String name = shorten(c.getName(), CARD_WIDTH - 2);
        String stats = "C:" + c.getCost() + " P:" + c.getPower();

        String desc = "No ability";
        if (!c.getAbilities().isEmpty() && c.getDescription() != null) {
            desc = c.getDescription();
        }
        desc = shorten(desc, CARD_WIDTH - 2);

        switch (lineIdx) {
            case 0:
                return topBottom;
            case 1:
                return "|" + center(name, CARD_WIDTH - 2) + "|";
            case 2:
                return "|" + padRight(stats, CARD_WIDTH - 2) + "|";
            case 3:
                return "|" + padRight(desc, CARD_WIDTH - 2) + "|";
            case 4:
                return topBottom;
            default:
                return " ".repeat(CARD_WIDTH);
        }
    }

    // ---------- fim de jogo / screens ----------

    @Override
    public void showGameOver(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        Player winner = game.getWinner();
        String title;

        if (winner == null) {
            title = "DRAW!";
        } else {
            title = winner.getName() + " WIN!";
        }

        int centerX = size.getColumns() / 2;
        int centerY = size.getRows() / 2;
        int titleX = centerX - title.length() / 2;

        g.putString(titleX, centerY - 1, title);
        g.putString(centerX - 15, centerY + 3, "Press a key to exit");

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showTurnScreen(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        TurnManager tm = game.getTurnManager();
        Player current = tm.getCurrentPlayer();

        String msg = "TURN " + current.getName().toUpperCase();
        String prompt = "Press any key to show the board";

        int centerX = size.getColumns() / 2;
        int centerY = size.getRows() / 2;

        int msgX = centerX - msg.length() / 2;
        int promptX = centerX - prompt.length() / 2;

        g.putString(msgX, centerY - 1, msg);
        g.putString(promptX, centerY + 1, prompt);

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showSurrenderWin(Player winner) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        String title    = winner.getName() + " WIN!";
        String subtitle = "Opponent surrenders the game.";
        String prompt   = "Press a key to return to menu";

        int centerX = size.getColumns() / 2;
        int centerY = size.getRows() / 2;

        int titleX    = centerX - title.length()    / 2;
        int subtitleX = centerX - subtitle.length() / 2;
        int promptX   = centerX - prompt.length()   / 2;

        g.putString(titleX,    centerY - 1, title);
        g.putString(subtitleX, centerY + 1, subtitle);
        g.putString(promptX,   centerY + 3, prompt);

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showRevealStageStart(Game game) throws Exception {
        TurnManager tm = game.getTurnManager();
        int round = tm.getRoundNumber();

        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int width = size.getColumns();
        int rows  = size.getRows();

        String header = "Round " + round + "  |  Reveal Stage";
        String center = "Reveal Stage";
        String prompt = "Press any key to start reveal";

        int headerRow = 1;
        int centerY   = rows / 2;

        g.putString(Math.max(0, (width - header.length()) / 2), headerRow, header);
        g.putString(Math.max(0, (width - center.length()) / 2), centerY, center);
        g.putString(Math.max(0, (width - prompt.length()) / 2), rows - 2, prompt);

        screen.refresh();
        screen.readInput();

        while (game.isRevealing() && !game.isFinished()) {
            Card next = tm.peekNextReveal();
            if (next != null) {
                next.setRevealed(true);
                drawRevealBoard(game, round, "Revealing card...", true);
                screen.refresh();
                try { Thread.sleep(700); } catch (InterruptedException ignored) {}
                next.setRevealed(false);
            }

            game.nextReveal();

            if (game.isFinished()) {
                drawRevealBoard(game, round, "Press any key to see the winner", false);
                screen.refresh();
                screen.readInput();
                return;
            }

            drawRevealBoard(game, round, "Resolving ability...", true);
            screen.refresh();
            try { Thread.sleep(700); } catch (InterruptedException ignored) {}
        }

        drawRevealBoard(game, round, "Press any key to continue", false);
        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showCardDestroy(Game game, Card card) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        String msg = "Destroying: " + card.getName();
        int centerX = size.getColumns() / 2;
        int centerY = size.getRows() / 2;

        g.putString(centerX - msg.length() / 2, centerY, msg);
        screen.refresh();

        try {
            Thread.sleep(200);
        } catch (InterruptedException ignored) {}
    }


    @Override
    public void showRevealStageEnd(Game game) throws Exception {
    }

    private void drawRevealBoard(Game game, int round, String bottomText, boolean useBacks) {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int width = size.getColumns();
        int rows  = size.getRows();

        String header = "Round " + round + "  |  Reveal Stage";
        int headerRow = 1;
        g.putString(Math.max(0, (width - header.length()) / 2), headerRow, header);

        int boardTop    = headerRow + 2;
        int boardBottom = rows - 4;

        int margin = 2;
        int availableWidth = width - 2 * margin;
        int colWidth = availableWidth / 3;
        int minColWidth = 2 * BOARD_CARD_WIDTH + BOARD_CARD_SPACING;
        if (colWidth < minColWidth) colWidth = minColWidth;
        int xStart = margin + (availableWidth - colWidth * 3) / 2;
        if (xStart < 0) xStart = 0;

        drawBoard(g, game, boardTop, boardBottom, colWidth, xStart,
                useBacks,
                false);

        if (bottomText != null && !bottomText.isEmpty()) {
            g.putString(Math.max(0, (width - bottomText.length()) / 2), rows - 2, bottomText);
        }

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void showErrorMessage(String message) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int boxWidth = 60;
        int boxHeight = 7;

        int x = (size.getColumns() - boxWidth) / 2;
        int y = (size.getRows()    - boxHeight) / 2;

        for (int row = 0; row < boxHeight; row++) {
            for (int col = 0; col < boxWidth; col++) {
                g.putString(x + col, y + row, " ");
            }
        }

        for (int col = 0; col < boxWidth; col++) {
            g.putString(x + col, y, "-");
            g.putString(x + col, y + boxHeight - 1, "-");
        }
        for (int row = 0; row < boxHeight; row++) {
            g.putString(x, y + row, "|");
            g.putString(x + boxWidth - 1, y + row, "|");
        }

        g.setForegroundColor(TextColor.ANSI.RED);
        String title = "ERROR";
        g.putString(x + 2, y + 1, shorten(title, boxWidth - 4));
        g.putString(x + 2, y + 3, shorten(message, boxWidth - 4));

        String hint = "[C] close";
        g.putString(x + 2, y + boxHeight - 2, hint);

        screen.refresh();

        while (true) {
            KeyStroke key = screen.readInput();
            if (key == null) continue;
            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();
                if (c == 'c' || c == 'C') break;
            }
        }

        g.setForegroundColor(TextColor.ANSI.WHITE);
        screen.clear();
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
