import java.util.ArrayList;
import java.util.List;

public class TurnManager {

    private final Game game;
    private final Player player1;
    private final Player player2;

    private Player currentPlayer;
    private int roundNumber = 1;

    // cards played in the current ROUND (both players)
    private final List<Card> cardsPlayedThisRound = new ArrayList<>();

    // track if we’re in the “first” or “second” half
    private boolean firstPlayerHasPlayed = false;
}
