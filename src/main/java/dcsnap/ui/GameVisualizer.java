package dcsnap.ui;

import dcsnap.input.UserAction;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Card;

public interface GameVisualizer {

    void init() throws Exception;
    void render(Game game);
    UserAction pollInput(Game game);
    void close() throws Exception;

    void moveLocation(int delta, Game game);
    void moveHand(int delta, Game game);
    void resetSelectionForCurrentPlayer(Game game);

    void showGameOver(Game game) throws Exception;
    void showTurnScreen(Game game) throws Exception;
    void showSurrenderWin(Player winner) throws Exception;

    void showRevealStageStart(Game game) throws Exception;
    void showRevealStageEnd(Game game) throws Exception;

    void showErrorMessage(String message) throws Exception;
    void showCardDestroy(Game game, Card card) throws Exception;
}
