import java.util.ArrayList;
import java.util.List;

public class TurnManager {

    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private int roundNumber = 1;


    private final List<Card> cardsPlayedThisRound = new ArrayList<>();

    private boolean firstPlayerHasPlayed = false;

    TurnManager(Game game){
        player1 = game.getPlayer1();
        player2 = game.getPlayer2();
    }

    public void nextTurn(){
        player1.incrementMaxenergy();
        player2.incrementMaxenergy();
        player1.refillEnergy();
        player2.refillEnergy();
        cardsPlayedThisRound.clear();
        roundNumber++;
        currentPlayer = player1;
    }
}
