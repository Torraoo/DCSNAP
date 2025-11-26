package dcsnap;

import java.util.ArrayList;
import java.util.List;

public class TurnManager {
    private Game game;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private int roundNumber = 1;


    private final List<Card> cardsPlayedThisRound = new ArrayList<>();

    private boolean isPlayer1Turn = true;

    public TurnManager(Game game){
        this.game = game;
        player1 = game.getPlayer1();
        player2 = game.getPlayer2();
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void cardPlayed(Card card) {
        cardsPlayedThisRound.add(card);
    }

    public void finishPlaying(Player p){
        if (isPlayer1Turn && p == player1){
            isPlayer1Turn = false;
        }else{
            nextTurn();
        }
    }

    private void revealAllCards(){
        for (Card c : cardsPlayedThisRound){
            c.activate(game);
        }
    }

    public void nextTurn(){
        revealAllCards();
        player1.incrementMaxenergy();
        player2.incrementMaxenergy();
        startTurn();
    }

    private void startTurn(){
        isPlayer1Turn = true;
        player1.refillEnergy();
        player2.refillEnergy();
        cardsPlayedThisRound.clear();
        roundNumber++;
        currentPlayer = player1;
    }
}
