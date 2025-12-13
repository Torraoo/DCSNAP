package dcsnap.ui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import dcsnap.model.GameMode;

import java.io.IOException;

public class StartScreen {

    public static GameMode show(Screen screen) {
        try {
            boolean running = true;
            boolean inModeMenu = false;
            GameMode chosenMode = null;

            int selectedTab = 0;

            while (running) {
                screen.doResizeIfNecessary();
                screen.clear();
                TextGraphics g = screen.newTextGraphics();

                TerminalSize size = screen.getTerminalSize();
                int width  = size.getColumns();
                int height = size.getRows();
                int centerX = width / 2;
                int centerY = height / 2;

                if (!inModeMenu) {
                    String title = "DC SNAP";
                    int titleRow = centerY - 5;
                    g.putString(centerX - title.length() / 2, titleRow, title);

                    String subtitle = "A DC-inspired card battler";
                    g.putString(centerX - subtitle.length() / 2, titleRow + 2, subtitle);

                    int tabsRow  = height - 3;

                    String playLabel      = (selectedTab == 0) ? "[ PLAY ]"         : "  PLAY  ";
                    String howToPlayLabel = (selectedTab == 1) ? "[ HOW TO PLAY ]"  : "  HOW TO PLAY  ";

                    String tabsLine = playLabel + "   " + howToPlayLabel;
                    g.putString(centerX - tabsLine.length() / 2, tabsRow, tabsLine);

                    String hint = "Use ←/→ to change | ENTER to select | ESC to exit";
                    g.putString(centerX - hint.length() / 2, titleRow + 6, hint);

                } else {
                    int blockHeight = 4;
                    int startRow = centerY - blockHeight / 2;

                    String title = "CHOOSE GAME MODE";
                    String opt1  = "[1] 1 vs 1 (Local)";
                    String hint  = "Press 1 to choose  |  ESC to go back";

                    g.putString(centerX - title.length() / 2, startRow,     title);
                    g.putString(centerX - opt1.length()  / 2, startRow + 1, opt1);
                    g.putString(centerX - hint.length()  / 2, startRow + 3, hint);
                }

                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.EOF) {
                    chosenMode = null;
                    running = false;

                } else if (key.getKeyType() == KeyType.Escape) {
                    if (inModeMenu) {
                        inModeMenu = false;
                    } else {
                        chosenMode = null;
                        running = false;
                    }

                } else if (!inModeMenu) {
                    if (key.getKeyType() == KeyType.ArrowLeft) {
                        selectedTab = 0;
                    } else if (key.getKeyType() == KeyType.ArrowRight) {
                        selectedTab = 1;
                    } else if (key.getKeyType() == KeyType.Enter) {
                        if (selectedTab == 0) {
                            inModeMenu = true;
                        } else {
                            showInstructions(screen);
                        }
                    }

                } else {
                    if (key.getKeyType() == KeyType.Character) {
                        char c = key.getCharacter();
                        if (c == '1') {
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

    private static void showInstructions(Screen screen) {
        boolean running = true;
        int page = 0;
        final int totalPages = 6;

        while (running) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();
            TerminalSize size = screen.getTerminalSize();

            int width  = size.getColumns();
            int height = size.getRows();

            String mainTitle = "HOW TO PLAY";
            int mainTitleRow = 1;
            g.putString(Math.max(0, (width - mainTitle.length()) / 2), mainTitleRow, mainTitle);

            String pageTitle = switch (page) {
                case 0 -> "THE GOAL";
                case 1 -> "ROUNDS, ENERGY & PLAYING CARDS";
                case 2 -> "ABILITIES & TRIGGERS";
                case 3 -> "REVEAL STAGE";
                case 4 -> "DECK SELECTION";
                case 5 -> "CONTROLS";
                default -> "";
            };

            int pageTitleRow = mainTitleRow + 2;
            g.putString(Math.max(0, (width - pageTitle.length()) / 2), pageTitleRow, pageTitle);

            int x = 8;
            int y = pageTitleRow + 3;
            int lineStep = 2;

            switch (page) {
                case 0 -> {
                    g.putString(x, y,                "• Objective: Win at least 2 of the 3 locations.");
                    g.putString(x, y + lineStep,     "• A location is won by having more total Power there.");
                    g.putString(x, y + 2 * lineStep, "• If locations are tied, total board Power decides the winner.");
                    g.putString(x, y + 3 * lineStep, "• If that is also tied, the match ends in a draw.");
                }
                case 1 -> {
                    g.putString(x, y,                "• The match lasts 6 rounds.");
                    g.putString(x, y + lineStep,     "• Each round, your maximum Energy increases by 1 (starting at 1).");
                    g.putString(x, y + 2 * lineStep, "• At the start of each round, your Energy refills to max.");
                    g.putString(x, y + 3 * lineStep, "• Cards have Cost and Power. You can only play if you can pay Cost.");
                    g.putString(x, y + 4 * lineStep, "• Each location can hold up to 4 cards per player.");
                    g.putString(x, y + 5 * lineStep, "• Your hand holds up to 7 cards (extra draws are discarded).");
                }
                case 2 -> {
                    g.putString(x, y,                "• Cards can have abilities that trigger at specific times.");
                    g.putString(x, y + lineStep,     "• On Reveal: Triggers when the card is revealed in the Reveal Stage.");
                    g.putString(x, y + 2 * lineStep, "• On Going: Always active while the card is on the board.");
                    g.putString(x, y + 3 * lineStep, "• On Move: Triggers when the card moves to another location.");
                    g.putString(x, y + 4 * lineStep, "• On Destroy: Triggers when the card is destroyed.");
                    g.putString(x, y + 5 * lineStep, "• Some abilities target allies, enemies, or specific locations.");
                }
                case 3 -> {
                    g.putString(x, y,                "• After both players end their turns, the Reveal Stage begins.");
                    g.putString(x, y + lineStep,     "• Cards are revealed one by one, and On Reveal abilities activate.");
                    g.putString(x, y + 2 * lineStep, "• Only revealed cards count their Power for winning locations.");
                    g.putString(x, y + 3 * lineStep, "• Ongoing abilities are recalculated as reveals resolve.");
                    g.putString(x, y + 4 * lineStep, "• After the Reveal Stage, the next round starts automatically.");
                }
                case 4 -> {
                    g.putString(x, y,                "• After choosing a game mode, both players select a prebuilt deck.");
                    g.putString(x, y + lineStep,     "• Use ←/→ to switch between available decks (pages).");
                    g.putString(x, y + 2 * lineStep, "• Use ↑/↓ to move through the deck's cards.");
                    g.putString(x, y + 3 * lineStep, "• Press I to inspect a card and read its full ability text.");
                    g.putString(x, y + 4 * lineStep, "• Press ENTER to confirm the deck for the current player.");
                    g.putString(x, y + 5 * lineStep, "• Player 1 selects first, then Player 2.");
                }
                case 5 -> {
                    g.putString(x, y,                "[←/→] Move location selection");
                    g.putString(x, y + lineStep,     "[↑/↓] Move card selection in hand");
                    g.putString(x, y + 2 * lineStep, "[ENTER] Play selected card to selected location");
                    g.putString(x, y + 3 * lineStep, "[I] Inspect selected card");
                    g.putString(x, y + 4 * lineStep, "[E] End your turn");
                    g.putString(x, y + 5 * lineStep, "[S] Surrender the game");
                }
            }

            String footer = "[←] Previous   [→] Next   [Q / ESC] Back   (" + (page + 1) + "/" + totalPages + ")";
            g.putString(Math.max(0, (width - footer.length()) / 2), height - 2, footer);

            try {
                screen.refresh();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            try {
                KeyStroke key = screen.readInput();
                if (key == null) continue;

                if (key.getKeyType() == KeyType.ArrowRight) {
                    if (page < totalPages - 1) page++;
                } else if (key.getKeyType() == KeyType.ArrowLeft) {
                    if (page > 0) page--;
                } else if (key.getKeyType() == KeyType.Escape) {
                    running = false;
                } else if (key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == 'q' || c == 'Q') {
                        running = false;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
