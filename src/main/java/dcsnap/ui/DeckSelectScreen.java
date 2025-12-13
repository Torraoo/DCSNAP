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
import java.util.List;

public final class DeckSelectScreen {

    private static final int CARD_WIDTH = 18;
    private static final int CARD_HEIGHT = 5;
    private static final int CARD_SPACING = 3;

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
        Deck d1 = showForPlayer(screen, "Player1");
        if (d1 == null) return null;

        Deck d2 = showForPlayer(screen, "Player2");
        if (d2 == null) return null;

        return new DeckSelection(d1, d2);
    }

    private static Deck showForPlayer(Screen screen, String player) {
        List<Deck> decks = DeckFactory.getPrebuiltDecks();
        int page = 0;
        selectedCardIndex = 0;
        inspecting = false;

        while (true) {
            try {
                screen.clear();
                screen.doResizeIfNecessary();
                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                Deck deck = decks.get(page);
                List<Card> cards = deck.getCards();

                int width = size.getColumns();
                int height = size.getRows();

                String title = "CHOOSE DECK - " + player.toUpperCase();
                g.putString((width - title.length()) / 2, 1, title);

                String deckName = deck.getName() + " (" + (page + 1) + "/" + decks.size() + ")";
                g.putString((width - deckName.length()) / 2, 3, deckName);

                g.putString(4, 6, deck.getDescription());

                g.putString(4, 9, "Cards (12):");

                int cardsPerRow = Math.max(1, (width - 8) / (CARD_WIDTH + CARD_SPACING));
                int startX = (width - (cardsPerRow * CARD_WIDTH + (cardsPerRow - 1) * CARD_SPACING)) / 2;
                int startY = 11;

                for (int i = 0; i < cards.size(); i++) {
                    int row = i / cardsPerRow;
                    int col = i % cardsPerRow;

                    int x = startX + col * (CARD_WIDTH + CARD_SPACING);
                    int y = startY + row * (CARD_HEIGHT + 1);

                    drawCard(g, cards.get(i), x, y, i == selectedCardIndex);
                }

                String footer = "[↑/↓] Select card   [I] Inspect   [ENTER] Select deck   [ESC] Back";
                g.putString((width - footer.length()) / 2, height - 2, footer);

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
                }

                if (key.getKeyType() == KeyType.ArrowLeft) {
                    page = (page - 1 + decks.size()) % decks.size();
                    selectedCardIndex = 0;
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

    private static void drawCard(TextGraphics g, Card c, int x, int y, boolean selected) {
        String border = selected ? "=" : "-";
        String top = "+" + border.repeat(CARD_WIDTH - 2) + "+";

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.putString(x, y, top);
        g.putString(x, y + 1, "|" + center(c.getName(), CARD_WIDTH - 2) + "|");
        g.putString(x, y + 2, "|" + pad("C:" + c.getCost() + " P:" + c.getPowerWithoutOngoing(), CARD_WIDTH - 2) + "|");
        g.putString(x, y + 3, "|" + pad(shorten(c.getDescription(), CARD_WIDTH - 2), CARD_WIDTH - 2) + "|");
        g.putString(x, y + 4, top);
    }

    private static void drawInspectPopup(TextGraphics g, TerminalSize size, Card card) {
        int boxWidth = 60;
        int boxHeight = 14;

        int x = (size.getColumns() - boxWidth) / 2;
        int y = (size.getRows() - boxHeight) / 2;

        for (int r = 0; r < boxHeight; r++) {
            g.putString(x, y + r, " ".repeat(boxWidth));
        }

        for (int i = 0; i < boxWidth; i++) {
            g.putString(x + i, y, "-");
            g.putString(x + i, y + boxHeight - 1, "-");
        }

        for (int i = 0; i < boxHeight; i++) {
            g.putString(x, y + i, "|");
            g.putString(x + boxWidth - 1, y + i, "|");
        }

        g.putString(x + 2, y + 1, card.getName());
        g.putString(x + 2, y + 3, "Cost: " + card.getCost() + "   Power: " + card.getPowerWithoutOngoing());

        String desc = card.getDescription();
        int dy = y + 5;

        while (!desc.isEmpty() && dy < y + boxHeight - 2) {
            int len = Math.min(boxWidth - 4, desc.length());
            g.putString(x + 2, dy, desc.substring(0, len));
            desc = desc.substring(len);
            dy++;
        }

        g.putString(x + 2, y + boxHeight - 2, "[I] close");
    }

    private static String pad(String s, int w) {
        return s.length() >= w ? s.substring(0, w) : s + " ".repeat(w - s.length());
    }

    private static String center(String s, int w) {
        if (s.length() >= w) return s.substring(0, w);
        int l = (w - s.length()) / 2;
        return " ".repeat(l) + s + " ".repeat(w - s.length() - l);
    }

    private static String shorten(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        return s.substring(0, max - 3) + "...";
    }
}
