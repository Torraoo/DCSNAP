package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import dcsnap.model.Card;
import dcsnap.model.Deck;
import dcsnap.model.DeckFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class DeckSelectScreen {

    private static final int CARD_WIDTH  = 18;
    private static final int CARD_HEIGHT = 6;   // slightly taller for nicer layout
    private static final int CARD_SPACING = 3;

    // --- Palette ---
    private static final TextColor BG          = new TextColor.RGB(10, 12, 18);
    private static final TextColor FRAME       = new TextColor.RGB(120, 135, 170);
    private static final TextColor MUTED       = new TextColor.RGB(160, 170, 190);
    private static final TextColor WHITE       = new TextColor.RGB(235, 240, 255);

    private static final TextColor NEON_CYAN   = new TextColor.RGB(70, 220, 255);
    private static final TextColor NEON_PURPLE = new TextColor.RGB(185, 120, 255);
    private static final TextColor GOLD        = new TextColor.RGB(255, 210, 120);

    private static boolean inspecting = false;
    private static Card inspectedCard = null;
    private static int selectedCardIndex = 0;

    public static final class DeckSelection {
        public final Deck deckP1;
        public final Deck deckP2;

        public DeckSelection(Deck d1, Deck d2) {
            this.deckP1 = d1;
            this.deckP2 = d2;
        }
    }

    public static DeckSelection show(Screen screen) {
        Deck d1 = showForPlayer(screen, "Player 1");
        if (d1 == null) return null;

        Deck d2 = showForPlayer(screen, "Player 2");
        if (d2 == null) return null;

        return new DeckSelection(d1, d2);
    }

    private static Deck showForPlayer(Screen screen, String player) {
        List<Deck> decks = DeckFactory.getPrebuiltDecks();
        int page = 0;
        selectedCardIndex = 0;
        inspecting = false;
        inspectedCard = null;

        while (true) {
            try {
                screen.doResizeIfNecessary();
                screen.clear();

                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                int width = size.getColumns();
                int height = size.getRows();
                int cx = width / 2;

                boolean blink = (System.currentTimeMillis() / 450) % 2 == 0;

                fillBackground(g, width, height);
                drawOuterFrame(g, width, height);

                Deck deck = decks.get(page);
                List<Card> cards = deck.getCards();

                // --- Header ---
                String badge = "DECK SELECT";
                drawBox(g, cx - (badge.length() + 10) / 2, 1, badge.length() + 10, 3, GOLD, BG);
                putCentered(g, width, 2, badge, GOLD, BG);

                String title = "CHOOSE DECK • " + player.toUpperCase();
                putCentered(g, width, 5, title, WHITE, BG);

                String deckName = deck.getName() + "   (" + (page + 1) + "/" + decks.size() + ")";
                drawDoubleBox(g, cx - (deckName.length() + 10) / 2, 7, deckName.length() + 10, 3, NEON_PURPLE, BG);
                putCentered(g, width, 8, deckName, NEON_CYAN, BG);

                // Description (wrapped)
                int descBoxW = Math.min(width - 10, 96);
                int descX = Math.max(2, cx - descBoxW / 2);
                int descY = 11;
                int descH = 5;

                drawBox(g, descX, descY, descBoxW, descH, FRAME, BG);
                putStringWrapped(g, descX + 2, descY + 1, descBoxW - 4, descH - 2, deck.getDescription(), MUTED, BG);

                // Cards label
                String cardsLabel = "CARDS (" + cards.size() + ")";
                g.setForegroundColor(GOLD);
                g.setBackgroundColor(BG);
                g.putString(descX, descY + descH + 1, cardsLabel);

                // --- Cards grid ---
                int gridTop = descY + descH + 3;
                int usableW = width - 8;
                int cardsPerRow = Math.max(1, usableW / (CARD_WIDTH + CARD_SPACING));
                int gridW = cardsPerRow * CARD_WIDTH + (cardsPerRow - 1) * CARD_SPACING;
                int startX = Math.max(2, (width - gridW) / 2);
                int startY = gridTop;

                for (int i = 0; i < cards.size(); i++) {
                    int row = i / cardsPerRow;
                    int col = i % cardsPerRow;

                    int x = startX + col * (CARD_WIDTH + CARD_SPACING);
                    int y = startY + row * (CARD_HEIGHT + 1);

                    // stop drawing if off-screen (avoid ugly overflow)
                    if (y + CARD_HEIGHT >= height - 4) break;

                    drawCard(g, cards.get(i), x, y, i == selectedCardIndex, blink);
                }

                // --- Footer (controls + page arrows) ---
                String footer = "←/→ Deck   ↑/↓ Card   I Inspect   ENTER Select   ESC Back";
                drawDoubleBox(g, cx - (footer.length() + 8) / 2, height - 3, footer.length() + 8, 3, FRAME, BG);
                putCentered(g, width, height - 2, footer, MUTED, BG);

                // left/right hints near deck name
                String arrows = (blink ? "◀" : " ") + "   " + (blink ? "▶" : " ");
                putCentered(g, width, 10, arrows, MUTED, BG);

                if (inspecting && inspectedCard != null) {
                    drawInspectPopup(g, size, inspectedCard);
                }

                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.Escape) return null;

                if (key.getKeyType() == KeyType.ArrowRight) {
                    page = (page + 1) % decks.size();
                    selectedCardIndex = 0;
                    inspecting = false;
                    inspectedCard = null;
                }

                if (key.getKeyType() == KeyType.ArrowLeft) {
                    page = (page - 1 + decks.size()) % decks.size();
                    selectedCardIndex = 0;
                    inspecting = false;
                    inspectedCard = null;
                }

                if (key.getKeyType() == KeyType.ArrowDown) {
                    selectedCardIndex = Math.min(cards.size() - 1, selectedCardIndex + 1);
                }

                if (key.getKeyType() == KeyType.ArrowUp) {
                    selectedCardIndex = Math.max(0, selectedCardIndex - 1);
                }

                if (key.getKeyType() == KeyType.Enter) {
                    return deck;
                }

                if (key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == 'i' || c == 'I') {
                        if (inspecting && inspectedCard == cards.get(selectedCardIndex)) {
                            inspecting = false;
                            inspectedCard = null;
                        } else {
                            inspecting = true;
                            inspectedCard = cards.get(selectedCardIndex);
                        }
                    }
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // ---------- Card rendering ----------

    private static void drawCard(TextGraphics g, Card c, int x, int y, boolean selected, boolean blink) {
        TextColor border = selected ? NEON_CYAN : FRAME;
        TextColor titleC = selected ? WHITE : WHITE;
        TextColor metaC  = selected ? GOLD : MUTED;
        TextColor descC  = selected ? WHITE : MUTED;

        // border type
        boolean strong = selected && blink;

        String tl = strong ? "╔" : "┌";
        String tr = strong ? "╗" : "┐";
        String bl = strong ? "╚" : "└";
        String br = strong ? "╝" : "┘";
        String hz = strong ? "═" : "─";
        String vt = strong ? "║" : "│";

        g.setBackgroundColor(BG);
        g.setForegroundColor(border);

        // top
        g.putString(x, y, tl + hz.repeat(CARD_WIDTH - 2) + tr);
        // middle lines
        for (int r = 1; r < CARD_HEIGHT - 1; r++) {
            g.putString(x, y + r, vt + " ".repeat(CARD_WIDTH - 2) + vt);
        }
        // bottom
        g.putString(x, y + CARD_HEIGHT - 1, bl + hz.repeat(CARD_WIDTH - 2) + br);

        // content
        String name = shorten(c.getName(), CARD_WIDTH - 4);
        g.setForegroundColor(titleC);
        g.putString(x + 2, y + 1, name);

        String meta = "C:" + c.getCost() + "  P:" + c.getPowerWithoutOngoing();
        meta = shorten(meta, CARD_WIDTH - 4);
        g.setForegroundColor(metaC);
        g.putString(x + 2, y + 2, meta);

        String desc = shorten(c.getDescription(), CARD_WIDTH - 4);
        g.setForegroundColor(descC);
        g.putString(x + 2, y + 3, desc);

        // selection marker
        if (selected) {
            g.setForegroundColor(NEON_PURPLE);
            g.putString(x + CARD_WIDTH - 2, y + 1, blink ? "◆" : "◇");
        }
    }

    // ---------- Inspect popup ----------

    private static void drawInspectPopup(TextGraphics g, TerminalSize size, Card card) {
        int w = Math.min(72, size.getColumns() - 6);
        int h = Math.min(18, size.getRows() - 6);

        int x = (size.getColumns() - w) / 2;
        int y = (size.getRows() - h) / 2;

        // dim area (simple)
        g.setBackgroundColor(BG);
        g.setForegroundColor(MUTED);

        drawDoubleBox(g, x, y, w, h, NEON_PURPLE, BG);

        String header = "CARD DETAILS";
        putCenteredAt(g, x, y + 1, w, header, GOLD, BG);

        String name = card.getName();
        putCenteredAt(g, x, y + 3, w, name, WHITE, BG);

        String stats = "Cost: " + card.getCost() + "    Power: " + card.getPowerWithoutOngoing();
        putCenteredAt(g, x, y + 5, w, stats, MUTED, BG);

        // Description box
        int dx = x + 3;
        int dy = y + 7;
        int dw = w - 6;
        int dh = h - 10;

        drawBox(g, dx, dy, dw, dh, FRAME, BG);
        putStringWrapped(g, dx + 2, dy + 1, dw - 4, dh - 2, card.getDescription(), WHITE, BG);

        String hint = "[I] close";
        putCenteredAt(g, x, y + h - 2, w, hint, MUTED, BG);
    }

    // ---------- Layout / drawing helpers ----------

    private static void fillBackground(TextGraphics g, int width, int height) {
        g.setForegroundColor(WHITE);
        g.setBackgroundColor(BG);
        String line = " ".repeat(Math.max(0, width));
        for (int row = 0; row < height; row++) g.putString(0, row, line);
    }

    private static void drawOuterFrame(TextGraphics g, int width, int height) {
        if (width < 4 || height < 4) return;

        g.setForegroundColor(FRAME);
        g.setBackgroundColor(BG);

        for (int x = 0; x < width; x++) {
            g.putString(x, 0, "─");
            g.putString(x, height - 1, "─");
        }
        for (int y = 0; y < height; y++) {
            g.putString(0, y, "│");
            g.putString(width - 1, y, "│");
        }
        g.putString(0, 0, "┌");
        g.putString(width - 1, 0, "┐");
        g.putString(0, height - 1, "└");
        g.putString(width - 1, height - 1, "┘");

        if (width > 12 && height > 8) {
            g.setForegroundColor(NEON_PURPLE);
            g.putString(2, 1, "✦");
            g.putString(width - 3, 1, "✦");
            g.putString(2, height - 2, "✦");
            g.putString(width - 3, height - 2, "✦");
        }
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

    private static void drawBox(TextGraphics g, int x, int y, int w, int h, TextColor fg, TextColor bg) {
        if (w < 2 || h < 2) return;
        int x2 = x + w - 1;
        int y2 = y + h - 1;

        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        for (int i = 1; i < w - 1; i++) {
            g.putString(x + i, y,  "─");
            g.putString(x + i, y2, "─");
        }
        for (int i = 1; i < h - 1; i++) {
            g.putString(x,  y + i, "│");
            g.putString(x2, y + i, "│");
        }
        g.putString(x,  y,  "┌");
        g.putString(x2, y,  "┐");
        g.putString(x,  y2, "└");
        g.putString(x2, y2, "┘");
    }

    private static void drawDoubleBox(TextGraphics g, int x, int y, int w, int h, TextColor fg, TextColor bg) {
        if (w < 2 || h < 2) return;
        int x2 = x + w - 1;
        int y2 = y + h - 1;

        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        for (int i = 1; i < w - 1; i++) {
            g.putString(x + i, y,  "═");
            g.putString(x + i, y2, "═");
        }
        for (int i = 1; i < h - 1; i++) {
            g.putString(x,  y + i, "║");
            g.putString(x2, y + i, "║");
        }
        g.putString(x,  y,  "╔");
        g.putString(x2, y,  "╗");
        g.putString(x,  y2, "╚");
        g.putString(x2, y2, "╝");
    }

    private static void putStringWrapped(TextGraphics g, int x, int y, int w, int h, String text, TextColor fg, TextColor bg) {
        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);

        if (text == null) text = "";
        List<String> lines = wrap(text, w);
        for (int i = 0; i < Math.min(h, lines.size()); i++) {
            g.putString(x, y + i, pad(lines.get(i), w));
        }
    }

    private static List<String> wrap(String s, int width) {
        List<String> out = new ArrayList<>();
        if (s == null) return out;

        String[] words = s.replace("\n", " ").split("\\s+");
        StringBuilder line = new StringBuilder();

        for (String w : words) {
            if (w.isEmpty()) continue;

            if (line.length() == 0) {
                line.append(w);
            } else if (line.length() + 1 + w.length() <= width) {
                line.append(" ").append(w);
            } else {
                out.add(line.toString());
                line.setLength(0);

                if (w.length() <= width) {
                    line.append(w);
                } else {
                    // hard break very long words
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

    private static String pad(String s, int w) {
        if (s == null) s = "";
        return s.length() >= w ? s.substring(0, w) : s + " ".repeat(w - s.length());
    }

    private static String shorten(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, max);
        return s.substring(0, max - 3) + "...";
    }
}
