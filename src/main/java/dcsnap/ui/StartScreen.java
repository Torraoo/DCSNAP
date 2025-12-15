package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import dcsnap.model.GameMode;

import java.io.IOException;

public class StartScreen {

    // --- Palette ---
    private static final TextColor BG          = new TextColor.RGB(10, 12, 18);
    private static final TextColor FRAME       = new TextColor.RGB(120, 135, 170);
    private static final TextColor MUTED       = new TextColor.RGB(160, 170, 190);
    private static final TextColor WHITE       = new TextColor.RGB(235, 240, 255);

    private static final TextColor NEON_CYAN   = new TextColor.RGB(70, 220, 255);
    private static final TextColor NEON_PURPLE = new TextColor.RGB(185, 120, 255);
    private static final TextColor GOLD        = new TextColor.RGB(255, 210, 120);

    // background “stars” (OLD STYLE)
    private static final char[] STAR_CHARS = new char[] {'.', '·', '•', '✦'};
    private static final TextColor[] STAR_COLORS = new TextColor[] {
            new TextColor.RGB(60, 75, 95),
            new TextColor.RGB(80, 95, 120),
            new TextColor.RGB(120, 135, 170),
            new TextColor.RGB(170, 185, 215)
    };

    public static GameMode show(Screen screen) {
        try {
            boolean running = true;
            boolean inModeMenu = false;
            GameMode chosenMode = null;

            int selectedTab = 0; // 0=PLAY, 1=HOW TO PLAY

            while (running) {
                screen.doResizeIfNecessary();
                screen.clear();

                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                int width  = size.getColumns();
                int height = size.getRows();
                int cx = width / 2;
                int cy = height / 2;

                boolean blink = (System.currentTimeMillis() / 450) % 2 == 0;

                fillBackground(g, width, height);
                drawStarfield(g, width, height);   // old stars
                drawOuterFrame(g, width, height);

                if (!inModeMenu) {
                    drawHome(g, width, height, cx, cy, selectedTab, blink);
                } else {
                    drawModeMenu(g, width, height, cx, cy, blink);
                }

                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.EOF) {
                    chosenMode = null;
                    running = false;
                    continue;
                }

                if (key.getKeyType() == KeyType.Escape) {
                    if (inModeMenu) inModeMenu = false;
                    else {
                        chosenMode = null;
                        running = false;
                    }
                    continue;
                }

                if (!inModeMenu) {
                    if (key.getKeyType() == KeyType.ArrowLeft) {
                        selectedTab = 0;
                    } else if (key.getKeyType() == KeyType.ArrowRight) {
                        selectedTab = 1;
                    } else if (key.getKeyType() == KeyType.Enter) {
                        if (selectedTab == 0) inModeMenu = true;
                        else showInstructions(screen);
                    }
                } else {
                    if (key.getKeyType() == KeyType.Character) {
                        Character ch = key.getCharacter();
                        if (ch != null && ch == '1') {
                            chosenMode = GameMode.PVP_LOCAL;
                            running = false;
                        }
                    }
                }
            }

            return chosenMode;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // =========================
    //            HOME
    // =========================

    private static void drawHome(TextGraphics g, int width, int height, int cx, int cy, int selectedTab, boolean blink) {
        // --- Logo panel (OLD ASCII) ---
        String[] logo = {
                "██████╗   ██████╗     ███████╗███╗   ██╗  █████╗  ██████╗ ",
                "██╔══██╗ ██╔════╝     ██╔════╝████╗  ██║ ██╔══██╗ ██╔══██╗",
                "██║  ██║ ██║          ███████╗██╔██╗ ██║ ███████║ ██████╔╝",
                "██║  ██║ ██║          ╚════██║██║╚██╗██║ ██╔══██║ ██╔═══╝ ",
                "██████╔╝ ╚██████╗     ███████║██║ ╚████║ ██║  ██║ ██║     ",
                "╚═════╝   ╚═════╝     ╚══════╝╚═╝  ╚═══╝ ╚═╝  ╚═╝ ╚═╝     "
        };

        int logoW = logo[0].length();
        int panelW = Math.min(width - 10, logoW + 10);
        int panelH = logo.length + 7;

        int panelX = Math.max(2, cx - panelW / 2);
        int panelY = Math.max(2, cy - panelH / 2 - 4);

        drawDoubleBox(g, panelX, panelY, panelW, panelH, NEON_PURPLE, BG);

        // Welcome badge
        String badge = "WELCOME TO";
        int badgeW = badge.length() + 10;
        int badgeX = cx - badgeW / 2;
        int badgeY = panelY + 1;
        drawBox(g, badgeX, badgeY, badgeW, 3, GOLD, BG);
        putCenteredColored(g, width, badgeY + 1, badge, GOLD, BG);

        // Logo shadow + main
        int logoTop = panelY + 4;
        for (int i = 0; i < logo.length; i++) {
            putCenteredColored(g, width, logoTop + i + 1, " " + logo[i], new TextColor.RGB(15, 60, 75), BG);
            putCenteredColored(g, width, logoTop + i, logo[i], NEON_CYAN, BG);
        }

        // Subtitle
        String subtitle = "A DC-inspired card battler";
        putCenteredColored(g, width, panelY + panelH - 1, subtitle, WHITE, BG);

        // Hint bar
        String hint = "←/→ Change   ENTER Select   ESC Back/Exit";
        int hintW = hint.length() + 8;
        int hintX = cx - hintW / 2;
        int hintY = panelY + panelH + 1;

        if (hintY + 2 < height - 6) {
            drawBox(g, hintX, hintY, hintW, 3, FRAME, BG);
            putCenteredColored(g, width, hintY + 1, hint, MUTED, BG);
        }

        // --- Bottom tabs ---
        int tabsY = height - 4;

        String playText = "PLAY";
        String howText  = "HOW TO PLAY";

        // ✅ seta sempre lá (só “pisca” a cor se quiseres)
        String leftMarker  = (selectedTab == 0) ? (blink ? "▶" : "▶") : " ";
        String rightMarker = (selectedTab == 1) ? (blink ? "▶" : "▶") : " ";

        String left  = leftMarker + " " + playText;
        String right = rightMarker + " " + howText;
        String tabsLine = left + "     " + right;

        int tabsBoxW = tabsLine.length() + 12;
        int tabsBoxX = cx - tabsBoxW / 2;

        drawDoubleBox(g, tabsBoxX, tabsY - 1, tabsBoxW, 3, FRAME, BG);

        int tabsStartX = Math.max(0, cx - tabsLine.length() / 2);
        g.setBackgroundColor(BG);

        g.setForegroundColor(selectedTab == 0 ? NEON_CYAN : MUTED);
        g.putString(tabsStartX, tabsY, left);

        g.setForegroundColor(MUTED);
        g.putString(tabsStartX + left.length(), tabsY, "     ");

        g.setForegroundColor(selectedTab == 1 ? NEON_CYAN : MUTED);
        g.putString(tabsStartX + left.length() + 5, tabsY, right);
    }

    private static void drawModeMenu(TextGraphics g, int width, int height, int cx, int cy, boolean blink) {
        String title = "CHOOSE GAME MODE";
        String opt1  = "1 vs 1 (Local)";
        String hint  = "Press 1 to confirm   •   ESC to go back";

        int boxW = Math.min(width - 12, Math.max(Math.max(title.length(), opt1.length()), hint.length()) + 16);
        int boxH = 11;
        int boxX = Math.max(2, cx - boxW / 2);
        int boxY = Math.max(2, cy - boxH / 2);

        drawDoubleBox(g, boxX, boxY, boxW, boxH, NEON_PURPLE, BG);

        putCenteredColored(g, width, boxY + 2, title, GOLD, BG);

        // seta aqui também nunca some
        String optionLine = "▶ " + "[1] " + opt1;
        drawBox(g, cx - (optionLine.length() + 10) / 2, boxY + 5, optionLine.length() + 10, 3, FRAME, BG);

        g.setForegroundColor(NEON_CYAN);
        putCenteredColored(g, width, boxY + 6, optionLine, NEON_CYAN, BG);

        putCenteredColored(g, width, boxY + 9, hint, MUTED, BG);
    }

    // =========================
    //        INSTRUCTIONS
    // =========================

    private static void showInstructions(Screen screen) {
        boolean running = true;
        int page = 0;
        final int totalPages = 6;

        while (running) {
            try {
                screen.doResizeIfNecessary();
                screen.clear();

                TextGraphics g = screen.newTextGraphics();
                TerminalSize size = screen.getTerminalSize();

                int width  = size.getColumns();
                int height = size.getRows();
                int cx = width / 2;

                boolean blink = (System.currentTimeMillis() / 450) % 2 == 0;

                fillBackground(g, width, height);
                drawStarfield(g, width, height); // old stars
                drawOuterFrame(g, width, height);

                putCenteredColored(g, width, 2, "HOW TO PLAY", GOLD, BG);

                String pageTitle = switch (page) {
                    case 0 -> "THE GOAL";
                    case 1 -> "ROUNDS, ENERGY & PLAYING CARDS";
                    case 2 -> "ABILITIES & TRIGGERS";
                    case 3 -> "REVEAL STAGE";
                    case 4 -> "DECK SELECTION";
                    case 5 -> "CONTROLS";
                    default -> "";
                };
                putCenteredColored(g, width, 4, pageTitle, NEON_CYAN, BG);

                String bar = progressBar(page + 1, totalPages, 24);
                putCenteredColored(g, width, 5, bar + "  (" + (page + 1) + "/" + totalPages + ")", MUTED, BG);

                int boxW = Math.min(width - 10, 96);
                int boxH = Math.min(height - 12, 18);
                int boxX = Math.max(2, cx - boxW / 2);
                int boxY = 7;

                drawDoubleBox(g, boxX, boxY, boxW, boxH, FRAME, BG);

                int x = boxX + 3;
                int y = boxY + 2;
                int step = 2;

                switch (page) {
                    case 0 -> {
                        g.putString(x, y,                "• Objective: Win at least 2 of the 3 locations.");
                        g.putString(x, y + step,         "• A location is won by having more total Power there.");
                        g.putString(x, y + 2 * step,     "• If locations are tied, total board Power decides the winner.");
                        g.putString(x, y + 3 * step,     "• If that is also tied, the match ends in a draw.");
                    }
                    case 1 -> {
                        g.putString(x, y,                "• The match lasts 6 rounds.");
                        g.putString(x, y + step,         "• Each round, your maximum Energy increases by 1 (starting at 1).");
                        g.putString(x, y + 2 * step,     "• At the start of each round, your Energy refills to max.");
                        g.putString(x, y + 3 * step,     "• Cards have Cost and Power. You can only play if you can pay Cost.");
                        g.putString(x, y + 4 * step,     "• Each location can hold up to 4 cards per player.");
                        g.putString(x, y + 5 * step,     "• Your hand holds up to 7 cards (extra draws are discarded).");
                    }
                    case 2 -> {
                        g.putString(x, y,                "• Cards can have abilities that trigger at specific times.");
                        g.putString(x, y + step,         "• On Reveal: Triggers when the card is revealed in the Reveal Stage.");
                        g.putString(x, y + 2 * step,     "• On Going: Always active while the card is on the board.");
                        g.putString(x, y + 3 * step,     "• On Move: Triggers when the card moves to another location.");
                        g.putString(x, y + 4 * step,     "• On Destroy: Triggers when the card is destroyed.");
                        g.putString(x, y + 5 * step,     "• Some abilities target allies, enemies, or specific locations.");
                    }
                    case 3 -> {
                        g.putString(x, y,                "• After both players end their turns, the Reveal Stage begins.");
                        g.putString(x, y + step,         "• Cards are revealed one by one, and On Reveal abilities activate.");
                        g.putString(x, y + 2 * step,     "• Only revealed cards count their Power for winning locations.");
                        g.putString(x, y + 3 * step,     "• Ongoing abilities are recalculated as reveals resolve.");
                        g.putString(x, y + 4 * step,     "• After the Reveal Stage, the next round starts automatically.");
                    }
                    case 4 -> {
                        g.putString(x, y,                "• After choosing a game mode, both players select a prebuilt deck.");
                        g.putString(x, y + step,         "• Use ←/→ to switch between available decks (pages).");
                        g.putString(x, y + 2 * step,     "• Use ↑/↓ to move through the deck's cards.");
                        g.putString(x, y + 3 * step,     "• Press I to inspect a card and read its full ability text.");
                        g.putString(x, y + 4 * step,     "• Press ENTER to confirm the deck for the current player.");
                        g.putString(x, y + 5 * step,     "• Player 1 selects first, then Player 2.");
                    }
                    case 5 -> {
                        g.putString(x, y,                "[←/→] Move location selection");
                        g.putString(x, y + step,         "[↑/↓] Move card selection in hand");
                        g.putString(x, y + 2 * step,     "[ENTER] Play selected card to selected location");
                        g.putString(x, y + 3 * step,     "[I] Inspect selected card");
                        g.putString(x, y + 4 * step,     "[E] End your turn");
                        g.putString(x, y + 5 * step,     "[S] Surrender the game");
                    }
                }

                // ✅ Footer: setas SEMPRE visíveis
                String prev = "◀ Prev";
                String next = "Next ▶";
                String back = "Q / ESC Back";
                String footer = prev + "   " + next + "   •   " + back;

                int fy = height - 3;
                drawBox(g, cx - (footer.length() + 8) / 2, fy - 1, footer.length() + 8, 3, FRAME, BG);


                int startX = Math.max(0, cx - footer.length() / 2);

                g.setBackgroundColor(BG);
                g.putString(startX, fy, prev);

                g.setForegroundColor(MUTED);
                g.putString(startX + prev.length(), fy, "   ");

                g.putString(startX + prev.length() + 3, fy, next);

                g.setForegroundColor(MUTED);
                g.putString(startX + prev.length() + 3 + next.length(), fy, "   •   ");

                g.putString(startX + prev.length() + 3 + next.length() + 7, fy, back);

                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.ArrowRight) {
                    if (page < totalPages - 1) page++;
                } else if (key.getKeyType() == KeyType.ArrowLeft) {
                    if (page > 0) page--;
                } else if (key.getKeyType() == KeyType.Escape) {
                    running = false;
                } else if (key.getKeyType() == KeyType.Character) {
                    Character c = key.getCharacter();
                    if (c != null && (c == 'q' || c == 'Q')) running = false;
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // =========================
    //     Background helpers
    // =========================

    private static void fillBackground(TextGraphics g, int width, int height) {
        g.setForegroundColor(WHITE);
        g.setBackgroundColor(BG);
        String line = " ".repeat(Math.max(0, width));
        for (int y = 0; y < height; y++) g.putString(0, y, line);
    }

    // OLD starfield: deterministic per frame based on time (no state)
    private static void drawStarfield(TextGraphics g, int width, int height) {
        long t = System.currentTimeMillis() / 120L;

        int left = 1, top = 1, right = width - 2, bottom = height - 2;
        if (right <= left || bottom <= top) return;

        int stars = Math.max(40, (width * height) / 90);

        for (int i = 0; i < stars; i++) {
            long seed = t * 1315423911L + i * 2654435761L;
            int x = left + (int) (Math.abs(seed) % (right - left + 1));
            int y = top + (int) (Math.abs(seed >> 11) % (bottom - top + 1));

            int idx = (int) (Math.abs(seed >> 21) % STAR_CHARS.length);
            g.setForegroundColor(STAR_COLORS[idx]);
            g.setBackgroundColor(BG);
            g.putString(x, y, String.valueOf(STAR_CHARS[idx]));
        }
    }

    // =========================
    //         UI helpers
    // =========================

    private static void putCenteredColored(TextGraphics g, int width, int row, String s, TextColor fg, TextColor bg) {
        int col = Math.max(0, (width - s.length()) / 2);
        g.setForegroundColor(fg);
        g.setBackgroundColor(bg);
        g.putString(col, row, s);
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

    private static String progressBar(int value, int max, int width) {
        int filled = (int) Math.round((value * 1.0 / max) * width);
        filled = Math.max(0, Math.min(width, filled));
        return "[" + "█".repeat(filled) + "░".repeat(width - filled) + "]";
    }
}
