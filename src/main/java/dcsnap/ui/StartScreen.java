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
                    int titleRow = centerY - 4;
                    g.putString(centerX - title.length() / 2, titleRow, title);

                    String subtitle = "Welcome to DC SNAP";
                    g.putString(centerX - subtitle.length() / 2, titleRow + 2, subtitle);

                    // Linha das tabs no fundo
                    int tabsRow  = height - 3;
                    int hintRow  = height - 2;

                    String playLabel     = (selectedTab == 0) ? "[ PLAY ]"        : "  PLAY  ";
                    String howToPlayLabel= (selectedTab == 1) ? "[ HOW TO PLAY ]" : "  HOW TO PLAY  ";

                    String tabsLine = playLabel + "   " + howToPlayLabel;
                    g.putString(centerX - tabsLine.length() / 2, tabsRow, tabsLine);

                    String hint = "Use ←/→ to change | ENTER to select | ESC to exit";
                    g.putString(centerX - hint.length() / 2, hintRow, hint);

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
                        selectedTab = 0; // PLAY
                    } else if (key.getKeyType() == KeyType.ArrowRight) {
                        selectedTab = 1; // HOW TO PLAY
                    } else if (key.getKeyType() == KeyType.Enter) {
                        if (selectedTab == 0) {
                            // PLAY
                            inModeMenu = true;
                        } else {
                            // HOW TO PLAY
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
        final int totalPages = 4;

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

            String pageTitle;
            switch (page) {
                case 0 -> pageTitle = "BASICS";
                case 1 -> pageTitle = "ENERGY & CARDS";
                case 2 -> pageTitle = "CONTROLS";
                case 3 -> pageTitle = "REVEAL STAGE & ENDGAME";
                default -> pageTitle = "";
            }

            int pageTitleRow = mainTitleRow + 2;
            g.putString(Math.max(0, (width - pageTitle.length()) / 2), pageTitleRow, pageTitle);

            int x = 8;
            int y = pageTitleRow + 3;
            int lineStep = 2;

            switch (page) {
                case 0 -> {
                    g.putString(x, y,                     "• Objective: Win more Power in at least 2 of the 3 locations.");
                    g.putString(x, y + lineStep,          "• The game lasts 6 rounds.");
                    g.putString(x, y + 2 * lineStep,      "• Each round both players play cards and then cards are revealed.");
                    g.putString(x, y + 3 * lineStep,      "• You play cards from your hand to one of the three locations.");
                }
                case 1 -> {
                    g.putString(x, y,                     "• Each round your max energy increases by 1 (starting at 1).");
                    g.putString(x, y + lineStep,          "• At the start of the round, your energy is refilled to max.");
                    g.putString(x, y + 2 * lineStep,      "• Each card has a Cost and a Power value.");
                    g.putString(x, y + 3 * lineStep,      "• You can only play cards if you have enough energy.");
                    g.putString(x, y + 4 * lineStep,      "• Each location can hold up to 4 of your cards.");
                    g.putString(x, y + 5 * lineStep,      "• Your hand can have up to 7 cards (extra draws are discarded).");
                }
                case 2 -> {
                    g.putString(x, y,                     "[←/→] Move location selection");
                    g.putString(x, y + lineStep,          "[↑/↓] Move card selection in hand");
                    g.putString(x, y + 2 * lineStep,      "[ENTER] Play selected card to selected location");
                    g.putString(x, y + 3 * lineStep,      "[I] Inspect selected card in hand");
                    g.putString(x, y + 4 * lineStep,      "[E] End your turn");
                    g.putString(x, y + 5 * lineStep,      "[S] Surrender the game");
                }
                case 3 -> {
                    g.putString(x, y,                     "• After both players end the turn, the Reveal Stage starts.");
                    g.putString(x, y + lineStep,          "• Cards are revealed one by one and On Reveal abilities trigger.");
                    g.putString(x, y + 2 * lineStep,      "• Only revealed cards count their Power in each location.");
                    g.putString(x, y + 3 * lineStep,      "• At the end of the final round:");
                    g.putString(x, y + 4 * lineStep,      "    - The player who wins more locations wins the game.");
                    g.putString(x, y + 5 * lineStep,      "    - If locations are tied, total Power on the board decides.");
                    g.putString(x, y + 6 * lineStep,      "    - If that is also tied, the game is a draw.");
                }
            }

            String footer = "[←] Previous   [→] Next   [Q / ESC] Back to menu   (" + (page + 1) + "/" + totalPages + ")";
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
