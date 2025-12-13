package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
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

    public static final class DeckSelection {
        public final Deck deckP1;
        public final Deck deckP2;

        public DeckSelection(Deck deckP1, Deck deckP2) {
            this.deckP1 = deckP1;
            this.deckP2 = deckP2;
        }
    }

    public static DeckSelection show(Screen screen) {
        Deck d1 = showForPlayer(screen, "Player1");
        if (d1 == null) return null;

        Deck d2 = showForPlayer(screen, "Player2");
        if (d2 == null) return null;

        return new DeckSelection(d1, d2);
    }

    public static Deck showForPlayer(Screen screen, String playerName) {
        List<Deck> decks = DeckFactory.getPrebuiltDecks();
        if (decks.isEmpty()) return null;

        int page = 0;

        while (true) {
            try {
                screen.doResizeIfNecessary();
                screen.clear();
                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                int width = size.getColumns();
                int height = size.getRows();

                Deck deck = decks.get(page);

                String title = "CHOOSE DECK - " + playerName.toUpperCase();
                g.putString(Math.max(0, (width - title.length()) / 2), 1, title);

                String deckLine = deck.getName() + "  (" + (page + 1) + "/" + decks.size() + ")";
                g.putString(Math.max(0, (width - deckLine.length()) / 2), 3, deckLine);

                g.putString(4, 5, "Summary:");
                drawWrapped(g, 4, 6, Math.max(10, width - 8), deck.getDescription());

                g.putString(4, 10, "Cards (12):");
                int y = 12;

                for (Card c : deck.getCards()) {
                    if (y >= height - 3) break;
                    String line = "- " + c.getName() + "  (Cost " + c.getCost() + ", Power " + c.getPowerWithoutOngoing() + ")";
                    g.putString(6, y, trimToWidth(line, Math.max(10, width - 8)));
                    y++;
                }

                String footer = "[←/→] Change deck   [ENTER] Select   [ESC] Back";
                g.putString(Math.max(0, (width - footer.length()) / 2), height - 2, footer);

                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.Escape) return null;
                if (key.getKeyType() == KeyType.EOF) return null;

                if (key.getKeyType() == KeyType.ArrowRight) {
                    page = (page + 1) % decks.size();
                } else if (key.getKeyType() == KeyType.ArrowLeft) {
                    page = (page - 1 + decks.size()) % decks.size();
                } else if (key.getKeyType() == KeyType.Enter) {
                    return decks.get(page);
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static String trimToWidth(String s, int max) {
        if (max <= 0) return "";
        if (s.length() <= max) return s;
        if (max <= 3) return s.substring(0, max);
        return s.substring(0, max - 3) + "...";
    }

    private static void drawWrapped(TextGraphics g, int x, int y, int width, String text) {
        if (text == null) return;
        String t = text.trim();
        int row = y;

        while (!t.isEmpty()) {
            int cut = Math.min(width, t.length());
            int lastSpace = t.lastIndexOf(' ', cut - 1);
            if (cut < t.length() && lastSpace > 0) cut = lastSpace;

            String line = t.substring(0, cut).trim();
            g.putString(x, row, line);

            row++;
            t = t.substring(cut).trim();
        }
    }
}
