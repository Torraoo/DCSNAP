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
                    // --- MAIN START SCREEN ---
                    int blockHeight = 4;
                    int startRow = centerY - blockHeight / 2;

                    String title = "DC SNAP";
                    String play  = "[ PLAY ]";
                    String hint  = "Press ENTER to play, H for help  |  ESC to exit";

                    g.putString(centerX - title.length() / 2, startRow,     title);
                    g.putString(centerX - play.length()  / 2, startRow + 1, play);
                    g.putString(centerX - hint.length()  / 2, startRow + 2, hint);

                } else {
                    // --- GAME MODE MENU (igual ao teu, só 1 modo por agora) ---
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
                        inModeMenu = false; // volta ao ecrã inicial
                    } else {
                        chosenMode = null;
                        running = false;
                    }

                } else if (!inModeMenu && key.getKeyType() == KeyType.Enter) {
                    // ENTER => ir escolher modo de jogo
                    inModeMenu = true;

                } else if (!inModeMenu && key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == 'h' || c == 'H') {
                        // abrir HOW TO PLAY
                        showInstructions(screen);
                    }

                } else if (inModeMenu && key.getKeyType() == KeyType.Character) {
                    char c = key.getCharacter();
                    if (c == '1') {
                        chosenMode = GameMode.PVP_LOCAL;
                        running = false;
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

            int titleRow = 1;
            String title = "HOW TO PLAY (" + (page + 1) + "/" + totalPages + ")";
            g.putString(Math.max(0, (width - title.length()) / 2), titleRow, title);

            int y = titleRow + 2;
            int x = 4; // margem esquerda

            switch (page) {
                case 0 -> {
                    g.putString(x, y,     "Basics");
                    g.putString(x, y + 2, "• Objective: Win more Power in at least 2 of the 3 locations.");
                    g.putString(x, y + 3, "• The game lasts 6 rounds.");
                    g.putString(x, y + 4, "• Each round both players play cards and then cards are revealed.");
                    g.putString(x, y + 5, "• You play cards from your hand to one of the three locations.");
                }
                case 1 -> {
                    g.putString(x, y,     "Energy & Cards");
                    g.putString(x, y + 2, "• Each round your max energy increases by 1 (starting at 1).");
                    g.putString(x, y + 3, "• At the start of the round, your energy is refilled to max.");
                    g.putString(x, y + 4, "• Each card has a Cost and a Power value.");
                    g.putString(x, y + 5, "• You can only play cards if you have enough energy.");
                    g.putString(x, y + 6, "• Each location can hold up to 4 of your cards.");
                    g.putString(x, y + 7, "• Your hand can have up to 7 cards (extra draws are discarded).");
                }
                case 2 -> {
                    g.putString(x, y,     "Controls");
                    g.putString(x, y + 2, "[←/→] Move location selection");
                    g.putString(x, y + 3, "[↑/↓] Move card selection in hand");
                    g.putString(x, y + 4, "[ENTER] Play selected card to selected location");
                    g.putString(x, y + 5, "[I] Inspect selected card in hand");
                    g.putString(x, y + 6, "[E] End your turn");
                    g.putString(x, y + 7, "[S] Surrender the game");
                    g.putString(x, y + 8, "[H] (optional) Open help during the game.");
                }
                case 3 -> {
                    g.putString(x, y,     "Reveal Stage & End of Game");
                    g.putString(x, y + 2, "• After both players end the turn, the Reveal Stage starts.");
                    g.putString(x, y + 3, "• Cards are revealed one by one and On Reveal abilities trigger.");
                    g.putString(x, y + 4, "• Only revealed cards count their Power in each location.");
                    g.putString(x, y + 5, "• At the end of the final round:");
                    g.putString(x, y + 6, "    - The player who wins more locations wins the game.");
                    g.putString(x, y + 7, "    - If locations are tied, total Power on the board decides.");
                    g.putString(x, y + 8, "    - If that is also tied, the game is a draw.");
                }
            }

            String footer = "[←] Previous   [→] Next   [Q / ESC] Back to menu";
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
