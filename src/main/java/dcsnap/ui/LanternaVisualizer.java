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
import java.util.ArrayList;
import java.util.List;

public class LanternaVisualizer implements GameVisualizer {

    private final Screen screen;

    private int selectedLocationIndex = 0;
    private int selectedHandIndex = 0;

    // Hand cards
    private static final int HAND_CARD_W = 18;
    private static final int HAND_CARD_H = 6;
    private static final int HAND_CARD_SPACING = 3;

    // Board mini cards
    private static final int BOARD_CARD_W = 14;
    private static final int BOARD_CARD_H = 5;
    private static final int BOARD_CARD_SPACING = 2;

    private boolean inspecting = false;
    private Card inspectedCard = null;

    // ---- Palette ----
    private static final TextColor BG          = new TextColor.RGB(10, 12, 18);
    private static final TextColor FRAME       = new TextColor.RGB(120, 135, 170);
    private static final TextColor MUTED       = new TextColor.RGB(160, 170, 190);
    private static final TextColor WHITE       = new TextColor.RGB(235, 240, 255);

    private static final TextColor NEON_CYAN   = new TextColor.RGB(70, 220, 255);
    private static final TextColor NEON_PURPLE = new TextColor.RGB(185, 120, 255);
    private static final TextColor GOLD        = new TextColor.RGB(255, 210, 120);

    private static final TextColor WIN_GREEN   = new TextColor.RGB(120, 255, 170);
    private static final TextColor LOSE_RED    = new TextColor.RGB(255, 120, 140);

    // ---- Stars ----
    private static final char[] STAR_CHARS = new char[]{'.', '·', '•', '✦'};
    private static final TextColor[] STAR_COLORS = new TextColor[]{
            new TextColor.RGB(55, 70, 90),
            new TextColor.RGB(85, 100, 125),
            new TextColor.RGB(120, 140, 175),
            new TextColor.RGB(180, 195, 225)
    };

    public LanternaVisualizer(Screen screen) {
        this.screen = screen;
    }

    @Override
    public void init() throws Exception {
        screen.setCursorPosition(null);
        screen.clear();
    }

    // ===================== MAIN RENDER =====================

    @Override
    public void render(Game game) {
        screen.doResizeIfNecessary();
        screen.clear();
        TextGraphics g = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();
        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;

        boolean blink = (System.currentTimeMillis() / 450) % 2 == 0;

        paintBackground(g, w, h);

        TurnManager tm = game.getTurnManager();
        Player viewer = tm.getCurrentPlayer();

        int headerY = 1;
        int footerY = h - 1;

        int handTop = h - (HAND_CARD_H + 6);
        if (handTop < 10) handTop = 10;

        int boardTop = headerY + 4;
        int boardBottom = handTop - 2;

        // Header
        String header = "ROUND " + tm.getRoundNumber() + "  •  " + viewer.getName().toUpperCase() + " TURN";
        drawDoubleBox(g, cx - (header.length() + 10) / 2, headerY, header.length() + 10, 3, FRAME, BG);
        putCentered(g, w, headerY + 1, header, WHITE, BG);

        // Board
        drawBoard(g, game, viewer, boardTop, boardBottom);

        // Hand
        String handTitle = "HAND";
        drawBox(g, cx - (handTitle.length() + 12) / 2, handTop - 1, handTitle.length() + 12, 3, FRAME, BG);
        putCentered(g, w, handTop, handTitle, WHITE, BG);

        drawHand(g, viewer, handTop + 2, w, blink);

        // Energy
        String energy = "ENERGY: " + viewer.getCurrentenergy() + " / " + viewer.getMaxenergy();
        int energyW = energy.length() + 10;
        int desiredEnergyY = handTop + HAND_CARD_H + 3;
        int energyY = Math.min(desiredEnergyY, h - 4);
        int energyX = Math.max(1, cx - energyW / 2);

        fillRect(g, energyX, energyY, energyW, 3, BG);
        drawBox(g, energyX, energyY, energyW, 3, GOLD, BG);
        putCenteredAt(g, energyX, energyY + 1, energyW, energy, GOLD, BG);

        // Footer
        String help = "←/→ Location   ↑/↓ Card   ENTER Play   I Inspect   E End Turn   S Surrender";
        g.setForegroundColor(MUTED);
        g.setBackgroundColor(BG);
        g.putString(0, footerY, help.substring(0, Math.min(help.length(), w)));

        // Inspect popup
        if (inspecting && inspectedCard != null) {
            drawInspectPopup(g, inspectedCard);
        }

        try {
            screen.refresh();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ===================== INPUT =====================

    @Override
    public UserAction pollInput(Game game) {
        try {
            KeyStroke key = screen.readInput();
            if (key == null) return null;

            if (key.getKeyType() == KeyType.EOF) return UserAction.surrender();

            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();

                if (c == 'i' || c == 'I') {
                    Player current = game.getTurnManager().getCurrentPlayer();
                    List<Card> hand = current.getHand();

                    if (hand.isEmpty()) {
                        inspecting = false;
                        inspectedCard = null;
                    } else {
                        if (selectedHandIndex >= hand.size()) selectedHandIndex = hand.size() - 1;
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
                case ArrowLeft:  return UserAction.navigateLocation(-1);
                case ArrowRight: return UserAction.navigateLocation(+1);
                case ArrowUp:    return UserAction.navigateHand(-1);
                case ArrowDown:  return UserAction.navigateHand(+1);
                case Enter: {
                    Player current = game.getTurnManager().getCurrentPlayer();
                    List<Card> hand = current.getHand();
                    if (!hand.isEmpty()) {
                        if (selectedHandIndex >= hand.size()) selectedHandIndex = hand.size() - 1;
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

    // ===================== BOARD =====================

    private void drawBoard(TextGraphics g, Game game, Player viewer, int top, int bottom) {
        int totalH = bottom - top + 1;
        if (totalH < 12) return;

        Board board = game.getBoard();
        List<Location> locs = board.getLocations();

        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        TerminalSize size = screen.getTerminalSize();
        int w = size.getColumns();

        int margin = 4;
        int availableW = w - 2 * margin;
        int colW = Math.max(24, availableW / 3);
        int xStart = Math.max(0, margin + (availableW - colW * 3) / 2);

        int centerY = top + totalH / 2;

        int p2CardsNear = centerY - 10;
        int p1CardsNear = centerY + 5;

        for (int i = 0; i < 3; i++) {
            Location loc = locs.get(i);
            int colX = xStart + i * colW;

            boolean selectedLoc = (i == selectedLocationIndex);
            TextColor locBorder = selectedLoc ? NEON_CYAN : FRAME;
            int boxW = Math.min(colW - 2, 26);
            int boxH = 7;
            int boxX = colX + (colW - boxW) / 2;
            int boxY = centerY - (boxH / 2);

            if (selectedLoc) drawDoubleBox(g, boxX, boxY, boxW, boxH, locBorder, BG);
            else drawBox(g, boxX, boxY, boxW, boxH, locBorder, BG);

            int p1Pow = loc.getPower(p1);
            int p2Pow = loc.getPower(p2);

            TextColor p1C = (p1Pow > p2Pow) ? GOLD : MUTED;
            TextColor p2C = (p2Pow > p1Pow) ? GOLD : MUTED;

            String name = "[" + loc.getName().toUpperCase() + "]";
            putCenteredAt(g, boxX, boxY + 3, boxW, name, WHITE, BG);

            putCenteredAt(g, boxX, boxY + 1, boxW, String.valueOf(p2Pow), p2C, BG);
            putCenteredAt(g, boxX, boxY + 5, boxW, String.valueOf(p1Pow), p1C, BG);

            drawBoardCardsInGrid(g, game, viewer, p2, loc.getCards(p2), colX, p2CardsNear, colW, true);
            drawBoardCardsInGrid(g, game, viewer, p1, loc.getCards(p1), colX, p1CardsNear, colW, false);
        }

        putCentered(g, w, top, "LOCATIONS", MUTED, BG);
    }

    private void drawBoardCardsInGrid(TextGraphics g, Game game, Player viewer, Player owner, List<Card> cards,
                                      int colX, int nearRow, int colW, boolean upside) {
        if (cards == null || cards.isEmpty()) return;

        int neededW = 2 * BOARD_CARD_W + BOARD_CARD_SPACING;
        int offset = Math.max(0, (colW - neededW) / 2);

        int leftX = colX + offset;
        int rightX = leftX + BOARD_CARD_W + BOARD_CARD_SPACING;

        int farRow = upside ? nearRow - (BOARD_CARD_H + 1) : nearRow + (BOARD_CARD_H + 1);

        Card c0 = getAt(cards, 0);
        Card c1 = getAt(cards, 1);
        Card c2 = getAt(cards, 2);
        Card c3 = getAt(cards, 3);

        if (c0 != null) drawBoardCard(g, game, viewer, owner, c0, leftX, nearRow);
        if (c1 != null) drawBoardCard(g, game, viewer, owner, c1, rightX, nearRow);
        if (c2 != null) drawBoardCard(g, game, viewer, owner, c2, leftX, farRow);
        if (c3 != null) drawBoardCard(g, game, viewer, owner, c3, rightX, farRow);
    }

    private Card getAt(List<Card> cards, int idx) {
        if (idx < 0 || idx >= cards.size()) return null;
        return cards.get(idx);
    }

    /**
     * Regras:
     * - Se c.isRevealed() -> SEMPRE face (mesmo em reveal stage futura)
     * - Se está em reveal stage e não está revelada -> back
     * - Fora de reveal stage: dono vê face, adversário não vê nada
     */
    private void drawBoardCard(TextGraphics g, Game game, Player viewer, Player owner, Card c, int x, int y) {
        boolean revealingStage = game.isRevealing();
        boolean viewerIsOwner = viewer != null && viewer.equals(owner);

        if (c.isRevealed()) {
            drawMiniCardFace(g, c, x, y);
            return;
        }

        if (revealingStage) {
            drawMiniCardBack(g, x, y);
            return;
        }

        if (viewerIsOwner) drawMiniCardFace(g, c, x, y);
        else clearMiniCardSlot(g, x, y);
    }

    private void drawMiniCardFace(TextGraphics g, Card c, int x, int y) {
        drawMiniFrame(g, x, y, BOARD_CARD_W, BOARD_CARD_H, FRAME);

        String name = shorten(safe(c.getName()), BOARD_CARD_W - 4);
        g.setForegroundColor(WHITE);
        g.setBackgroundColor(BG);
        g.putString(x + 2, y + 1, center(name, BOARD_CARD_W - 4));

        String cost = "C:" + c.getCost();
        String pow  = "P:" + c.getPower();

        g.setBackgroundColor(BG);
        g.setForegroundColor(getCostColor(c));
        g.putString(x + 2, y + 2, cost);

        g.setForegroundColor(getPowerColor(c));
        g.putString(x + BOARD_CARD_W - 2 - pow.length(), y + 2, pow);

        String tag = abilityTag(c);
        g.setForegroundColor(MUTED);
        g.putString(x + 2, y + 3, shorten(tag, BOARD_CARD_W - 4));
    }

    private void drawMiniCardBack(TextGraphics g, int x, int y) {
        drawMiniFrame(g, x, y, BOARD_CARD_W, BOARD_CARD_H, NEON_PURPLE);
        g.setForegroundColor(MUTED);
        g.setBackgroundColor(BG);
        g.putString(x + 2, y + 2, center("DC SNAP", BOARD_CARD_W - 4));
    }

    private void drawMiniFrame(TextGraphics g, int x, int y, int w, int h, TextColor border) {
        g.setForegroundColor(border);
        g.setBackgroundColor(BG);

        String top = "┌" + "─".repeat(w - 2) + "┐";
        String bot = "└" + "─".repeat(w - 2) + "┘";
        g.putString(x, y, top);
        for (int i = 1; i < h - 1; i++) g.putString(x, y + i, "│" + " ".repeat(w - 2) + "│");
        g.putString(x, y + h - 1, bot);
    }

    // ===================== HAND =====================

    private void drawHand(TextGraphics g, Player player, int top, int screenW, boolean blink) {
        List<Card> hand = player.getHand();
        int n = hand.size();

        if (n == 0) {
            putCentered(g, screenW, top + 2, "[no cards]", MUTED, BG);
            return;
        }

        int totalW = n * HAND_CARD_W + (n - 1) * HAND_CARD_SPACING;
        int xStart = Math.max(2, (screenW - totalW) / 2);

        for (int i = 0; i < n; i++) {
            int x = xStart + i * (HAND_CARD_W + HAND_CARD_SPACING);
            boolean selected = (i == selectedHandIndex);
            drawHandCard(g, hand.get(i), x, top, selected, blink);
        }
    }

    private void drawHandCard(TextGraphics g, Card c, int x, int y, boolean selected, boolean blink) {
        TextColor border = selected ? NEON_CYAN : FRAME;

        String tl = selected ? "╔" : "┌";
        String tr = selected ? "╗" : "┐";
        String bl = selected ? "╚" : "└";
        String br = selected ? "╝" : "┘";
        String hz = selected ? "═" : "─";
        String vt = selected ? "║" : "│";

        g.setForegroundColor(border);
        g.setBackgroundColor(BG);

        g.putString(x, y, tl + hz.repeat(HAND_CARD_W - 2) + tr);
        for (int r = 1; r < HAND_CARD_H - 1; r++) {
            g.putString(x, y + r, vt + " ".repeat(HAND_CARD_W - 2) + vt);
        }
        g.putString(x, y + HAND_CARD_H - 1, bl + hz.repeat(HAND_CARD_W - 2) + br);

        String name = shorten(safe(c.getName()), HAND_CARD_W - 4);
        g.setForegroundColor(WHITE);
        g.putString(x + 2, y + 1, padRight(name, HAND_CARD_W - 4));

        String cost = "C:" + c.getCost();
        String pow  = "P:" + c.getPower();

        g.setForegroundColor(getCostColor(c));
        g.putString(x + 2, y + 2, cost);

        g.setForegroundColor(getPowerColor(c));
        g.putString(x + HAND_CARD_W - 2 - pow.length(), y + 2, pow);

        String desc = safe(c.getDescription());
        if (desc.isEmpty()) desc = "No ability";
        desc = shorten(desc, HAND_CARD_W - 4);

        g.setForegroundColor(selected ? WHITE : MUTED);
        g.putString(x + 2, y + 3, padRight(desc, HAND_CARD_W - 4));

        if (selected) {
            g.setForegroundColor(NEON_PURPLE);
            g.putString(x + HAND_CARD_W - 2, y + 1, blink ? "◆" : "◇");
        }
    }

    // ===================== POPUPS =====================

    private void drawInspectPopup(TextGraphics g, Card card) {
        TerminalSize size = screen.getTerminalSize();
        int w = Math.min(78, size.getColumns() - 6);
        int h = Math.min(18, size.getRows() - 6);

        int x = (size.getColumns() - w) / 2;
        int y = (size.getRows() - h) / 2;

        fillRect(g, x, y, w, h, BG);
        drawDoubleBox(g, x, y, w, h, NEON_PURPLE, BG);

        putCenteredAt(g, x, y + 1, w, "CARD DETAILS", GOLD, BG);
        putCenteredAt(g, x, y + 3, w, shorten(safe(card.getName()), w - 6), WHITE, BG);

        String stats = "Cost: " + card.getCost() + "    Power: " + card.getPower();
        putCenteredAt(g, x, y + 5, w, shorten(stats, w - 6), MUTED, BG);

        int dx = x + 3;
        int dy = y + 7;
        int dw = w - 6;
        int dh = h - 10;

        fillRect(g, dx, dy, dw, dh, BG);
        drawBox(g, dx, dy, dw, dh, FRAME, BG);

        String desc = safe(card.getDescription());
        if (desc.isEmpty()) desc = "No ability";
        putStringWrapped(g, dx + 2, dy + 1, dw - 4, dh - 2, desc, WHITE, BG);

        putCenteredAt(g, x, y + h - 2, w, "[I] close", MUTED, BG);
    }

    // ===================== STAGES =====================

    @Override
    public void showTurnScreen(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;
        int cy = h / 2;

        paintBackground(g, w, h);

        Player current = game.getTurnManager().getCurrentPlayer();
        String title = "TURN • " + current.getName().toUpperCase();
        String prompt = "Press any key to show the board";

        int bx = cx - (title.length() + 16) / 2;
        int bw = title.length() + 16;

        fillRect(g, bx, cy - 3, bw, 7, BG);
        drawDoubleBox(g, bx, cy - 3, bw, 7, FRAME, BG);
        putCentered(g, w, cy - 1, title, NEON_CYAN, BG);
        putCentered(g, w, cy + 1, prompt, MUTED, BG);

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

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;
        int cy = h / 2;

        paintBackground(g, w, h);

        String header = "ROUND " + round + "  •  REVEAL STAGE";
        fillRect(g, cx - (header.length() + 10) / 2, 1, header.length() + 10, 3, BG);
        drawDoubleBox(g, cx - (header.length() + 10) / 2, 1, header.length() + 10, 3, FRAME, BG);
        putCentered(g, w, 2, header, GOLD, BG);

        String prompt = "Press any key to start reveal";
        fillRect(g, cx - (prompt.length() + 14) / 2, cy - 2, prompt.length() + 14, 5, BG);
        drawDoubleBox(g, cx - (prompt.length() + 14) / 2, cy - 2, prompt.length() + 14, 5, NEON_PURPLE, BG);
        putCentered(g, w, cy, prompt, MUTED, BG);

        screen.refresh();
        screen.readInput();

        while (game.isRevealing() && !game.isFinished()) {
            Card next = tm.peekNextReveal();
            if (next == null) break;

            next.setRevealed(true);

            drawRevealBoard(game, round, "Revealing card…");
            screen.refresh();
            try { Thread.sleep(650); } catch (InterruptedException ignored) {}

            game.nextReveal();

            if (game.isFinished()) break;

            drawRevealBoard(game, round, "Resolving ability…");
            screen.refresh();
            try { Thread.sleep(650); } catch (InterruptedException ignored) {}
        }

        String endText = game.isFinished()
                ? "Press any key to see the winner"
                : "Press any key to continue";

        drawRevealBoard(game, round, endText);
        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showRevealStageEnd(Game game) throws Exception { }

    private void drawRevealBoard(Game game, int round, String bottomText) {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;

        paintBackground(g, w, h);

        String header = "ROUND " + round + "  •  REVEAL STAGE";
        fillRect(g, cx - (header.length() + 10) / 2, 1, header.length() + 10, 3, BG);
        drawDoubleBox(g, cx - (header.length() + 10) / 2, 1, header.length() + 10, 3, FRAME, BG);
        putCentered(g, w, 2, header, GOLD, BG);

        int boardTop = 5;
        int boardBottom = h - 5;

        Player viewer = game.getTurnManager().getCurrentPlayer();
        drawBoard(g, game, viewer, boardTop, boardBottom);

        if (bottomText != null && !bottomText.isEmpty()) {
            int bw = bottomText.length() + 12;
            int bx = Math.max(1, cx - bw / 2);
            int by = h - 3;
            fillRect(g, bx, by, bw, 3, BG);
            drawBox(g, bx, by, bw, 3, FRAME, BG);
            putCenteredAt(g, bx, by + 1, bw, bottomText, MUTED, BG);
        }
    }

    @Override
    public void showGameOver(Game game) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;
        int cy = h / 2;

        paintBackground(g, w, h);

        Player winner = game.getWinner();

        String title;
        TextColor accent;

        if (winner == null) {
            title = "DRAW!";
            accent = GOLD;
        } else {
            title = winner.getName().toUpperCase() + " WINS!";
            accent = WIN_GREEN;
        }

        String prompt = "Press any key to exit";

        int boxW = Math.max(title.length(), prompt.length()) + 18;
        int boxH = 9;

        fillRect(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, BG);
        drawDoubleBox(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, NEON_PURPLE, BG);
        putCenteredAt(g, cx - boxW / 2, cy - 2, boxW, title, accent, BG);
        putCenteredAt(g, cx - boxW / 2, cy + 1, boxW, prompt, MUTED, BG);

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showSurrenderWin(Player winner) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;
        int cy = h / 2;

        paintBackground(g, w, h);

        String title = winner.getName().toUpperCase() + " WINS!";
        String sub = "Opponent surrendered.";
        String prompt = "Press any key to return to menu";

        int boxW = Math.max(Math.max(title.length(), sub.length()), prompt.length()) + 18;
        int boxH = 11;

        fillRect(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, BG);
        drawDoubleBox(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, NEON_PURPLE, BG);
        putCenteredAt(g, cx - boxW / 2, cy - 3, boxW, title, WIN_GREEN, BG);
        putCenteredAt(g, cx - boxW / 2, cy - 1, boxW, sub, MUTED, BG);
        putCenteredAt(g, cx - boxW / 2, cy + 2, boxW, prompt, MUTED, BG);

        screen.refresh();
        screen.readInput();
    }

    @Override
    public void showErrorMessage(String message) throws Exception {
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        TerminalSize size = screen.getTerminalSize();

        int w = size.getColumns();
        int h = size.getRows();
        int cx = w / 2;
        int cy = h / 2;

        paintBackground(g, w, h);

        String title = "ERROR";
        String msg = safe(message);
        String prompt = "[C] close";

        int boxW = Math.max(Math.max(title.length(), msg.length()), prompt.length()) + 18;
        int boxH = 9;

        fillRect(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, BG);
        drawDoubleBox(g, cx - boxW / 2, cy - boxH / 2, boxW, boxH, LOSE_RED, BG);
        putCenteredAt(g, cx - boxW / 2, cy - 2, boxW, title, GOLD, BG);
        putCenteredAt(g, cx - boxW / 2, cy, boxW, shorten(msg, boxW - 6), WHITE, BG);
        putCenteredAt(g, cx - boxW / 2, cy + 2, boxW, prompt, MUTED, BG);

        screen.refresh();

        while (true) {
            KeyStroke key = screen.readInput();
            if (key == null) continue;
            if (key.getKeyType() == KeyType.Character) {
                char c = key.getCharacter();
                if (c == 'c' || c == 'C') break;
            }
        }
        screen.clear();
    }

    // ===================== BACKGROUND =====================

    private void paintBackground(TextGraphics g, int w, int h) {
        fillBackground(g, w, h);
        drawStarfield(g, w, h);
        drawOuterFrame(g, w, h);
    }

    private static void fillBackground(TextGraphics g, int w, int h) {
        g.setForegroundColor(WHITE);
        g.setBackgroundColor(BG);
        String line = " ".repeat(Math.max(0, w));
        for (int y = 0; y < h; y++) g.putString(0, y, line);
    }

    private static void drawStarfield(TextGraphics g, int w, int h) {
        drawStarLayer(g, w, h, 1, 110, 38);
        drawStarLayer(g, w, h, 2, 170, 58);
    }

    private static void drawStarLayer(TextGraphics g, int w, int h, int layer, int timeDiv, int densityDiv) {
        int left = 1, top = 1, right = w - 2, bottom = h - 2;
        if (right <= left || bottom <= top) return;

        long t = System.currentTimeMillis() / timeDiv;

        int stars = Math.max(40, (w * h) / densityDiv);
        int spanX = (right - left + 1);
        int spanY = (bottom - top + 1);

        for (int i = 0; i < stars; i++) {
            long seed = mix64((t + layer * 99991L) ^ (i * 2654435761L));

            int baseX = (int) Math.floorMod(seed, spanX);
            int baseY = (int) Math.floorMod(seed >>> 16, spanY);

            int driftX = (int) Math.floorMod(t * layer, spanX);
            int driftY = (int) Math.floorMod((t / 2) * (layer - 1), spanY);

            int x = left + Math.floorMod(baseX - driftX, spanX);
            int y = top + Math.floorMod(baseY + driftY, spanY);

            int idx = (int) Math.floorMod(seed >>> 32, STAR_CHARS.length);
            int col = (int) Math.floorMod(seed >>> 40, STAR_COLORS.length);

            g.setForegroundColor(STAR_COLORS[col]);
            g.setBackgroundColor(BG);
            g.putString(x, y, String.valueOf(STAR_CHARS[idx]));
        }
    }

    private static long mix64(long z) {
        z += 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private static void drawOuterFrame(TextGraphics g, int w, int h) {
        if (w < 4 || h < 4) return;

        g.setForegroundColor(FRAME);
        g.setBackgroundColor(BG);

        for (int x = 0; x < w; x++) {
            g.putString(x, 0, "─");
            g.putString(x, h - 1, "─");
        }
        for (int y = 0; y < h; y++) {
            g.putString(0, y, "│");
            g.putString(w - 1, y, "│");
        }
        g.putString(0, 0, "┌");
        g.putString(w - 1, 0, "┐");
        g.putString(0, h - 1, "└");
        g.putString(w - 1, h - 1, "┘");

        if (w > 12 && h > 8) {
            g.setForegroundColor(NEON_PURPLE);
            g.putString(2, 1, "✦");
            g.putString(w - 3, 1, "✦");
            g.putString(2, h - 2, "✦");
            g.putString(w - 3, h - 2, "✦");
        }
    }

    // ===================== BOX HELPERS =====================

    private static void fillRect(TextGraphics g, int x, int y, int w, int h, TextColor bg) {
        if (w <= 0 || h <= 0) return;
        g.setBackgroundColor(bg);
        g.setForegroundColor(WHITE);
        String line = " ".repeat(Math.max(0, w));
        for (int r = 0; r < h; r++) g.putString(x, y + r, line);
    }

    private static void drawBox(TextGraphics g, int x, int y, int w, int h, TextColor fg, TextColor bg) {
        if (w < 2 || h < 2) return;
        int x2 = x + w - 1;
        int y2 = y + h - 1;

        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        for (int i = 1; i < w - 1; i++) {
            g.putString(x + i, y, "─");
            g.putString(x + i, y2, "─");
        }
        for (int i = 1; i < h - 1; i++) {
            g.putString(x, y + i, "│");
            g.putString(x2, y + i, "│");
        }
        g.putString(x, y, "┌");
        g.putString(x2, y, "┐");
        g.putString(x, y2, "└");
        g.putString(x2, y2, "┘");
    }

    private static void drawDoubleBox(TextGraphics g, int x, int y, int w, int h, TextColor fg, TextColor bg) {
        if (w < 2 || h < 2) return;
        int x2 = x + w - 1;
        int y2 = y + h - 1;

        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        for (int i = 1; i < w - 1; i++) {
            g.putString(x + i, y, "═");
            g.putString(x + i, y2, "═");
        }
        for (int i = 1; i < h - 1; i++) {
            g.putString(x, y + i, "║");
            g.putString(x2, y + i, "║");
        }
        g.putString(x, y, "╔");
        g.putString(x2, y, "╗");
        g.putString(x, y2, "╚");
        g.putString(x2, y2, "╝");
    }

    private static void putCentered(TextGraphics g, int width, int row, String s, TextColor fg, TextColor bg) {
        int col = Math.max(0, (width - s.length()) / 2);
        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);
        g.putString(col, row, s);
    }

    private static void putCenteredAt(TextGraphics g, int x, int row, int w, String s, TextColor fg, TextColor bg) {
        int col = x + Math.max(0, (w - s.length()) / 2);
        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);
        g.putString(col, row, s);
    }

    private static void putStringWrapped(TextGraphics g, int x, int y, int w, int h, String text, TextColor fg, TextColor bg) {
        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        List<String> lines = wrap(text, w);
        for (int i = 0; i < Math.min(h, lines.size()); i++) {
            g.putString(x, y + i, padRight(lines.get(i), w));
        }
    }

    private static List<String> wrap(String s, int width) {
        List<String> out = new ArrayList<>();
        if (s == null) return out;

        String[] words = s.replace("\n", " ").split("\\s+");
        StringBuilder line = new StringBuilder();

        for (String w : words) {
            if (w.isEmpty()) continue;

            if (line.length() == 0) line.append(w);
            else if (line.length() + 1 + w.length() <= width) line.append(" ").append(w);
            else {
                out.add(line.toString());
                line.setLength(0);
                if (w.length() <= width) line.append(w);
                else {
                    int i = 0;
                    while (i < w.length()) {
                        int end = Math.min(i + width, w.length());
                        out.add(w.substring(i, end));
                        i = end;
                    }
                }
            }
        }
        if (line.length() > 0) out.add(line.toString());
        return out;
    }

    // ===================== TEXT HELPERS =====================

    private static String safe(String s) { return (s == null) ? "" : s; }

    private static String shorten(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, max);
        return s.substring(0, max - 3) + "...";
    }

    private static String padRight(String s, int w) {
        if (s == null) s = "";
        if (s.length() >= w) return s.substring(0, w);
        return s + " ".repeat(w - s.length());
    }

    private static String center(String s, int w) {
        if (s == null) s = "";
        if (s.length() >= w) return s.substring(0, w);
        int spaces = w - s.length();
        int left = spaces / 2;
        int right = spaces - left;
        return " ".repeat(left) + s + " ".repeat(right);
    }

    private static String abilityTag(Card c) {
        String d = safe(c.getDescription()).toLowerCase();
        if (d.contains("on reveal")) return "On Reveal";
        if (d.contains("on going") || d.contains("ongoing")) return "Ongoing";
        if (d.contains("when moved") || d.contains("on move")) return "On Move";
        if (d.contains("destroy")) return "Destroy";
        if (d.isEmpty()) return "—";
        return shorten(c.getDescription(), 10);
    }

    private void clearMiniCardSlot(TextGraphics g, int x, int y) {
        fillRect(g, x, y, BOARD_CARD_W, BOARD_CARD_H, BG);
    }

    // ===================== COLORS FOR STATS =====================

    private TextColor getCostColor(Card c) {
        if (c.getCost() > c.getBaseCost()) return TextColor.ANSI.RED;
        if (c.getCost() < c.getBaseCost()) return TextColor.ANSI.GREEN;
        return WHITE;
    }

    private TextColor getPowerColor(Card c) {
        if (c.getPower() > c.getBasePower()) return TextColor.ANSI.GREEN;
        if (c.getPower() < c.getBasePower()) return TextColor.ANSI.RED;
        return WHITE;
    }
}
