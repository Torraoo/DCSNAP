package dcsnap.model;

import java.util.ArrayList;
import java.util.List;

public class TurnManager {
    private Game game;
    private Player player1;
    private Player player2;
    private int roundNumber = 1;
    private int maxround = 6;

    private boolean revealing = false;
    private int revealIndex = 0;


    private final List<Card> cardsPlayedThisRound = new ArrayList<>();

    private boolean isPlayer1Turn = true;

    public TurnManager(Game game){
        this.game = game;
        player1 = game.getPlayer1();
        player2 = game.getPlayer2();
    }

    public void startGame() {
        roundNumber = 1;
        isPlayer1Turn = true;
        cardsPlayedThisRound.clear();

        player1.refillEnergy();
        player2.refillEnergy();
    }

    public Player getCurrentPlayer() {
        return isPlayer1Turn ? player1 : player2;
    }

    public int getMaxround(){
        return maxround;
    }

    public void setMaxround(int round){
        this.maxround = round;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void cardPlayed(Card card) {
        card.setRevealed(false);
        cardsPlayedThisRound.add(card);
    }



    public boolean isPlayersTurn(Player p) {
        return p == getCurrentPlayer();
    }


    public boolean isRevealing() {
        return revealing;
    }

    public void startRevealPhase() {

        if (cardsPlayedThisRound.isEmpty()) {
            nextTurn();
            return;
        }
        revealing = true;
        revealIndex = 0;

    }

    private boolean hasMoreReveals() {
        return revealing && revealIndex < cardsPlayedThisRound.size();
    }

    public void revealNext() {
        if (!hasMoreReveals()) {
            return;
        }

        Card c = cardsPlayedThisRound.get(revealIndex++);
        c.activate(game);

        c.setRevealed(true);

        if (!hasMoreReveals()) {
            revealing = false;
            nextTurn();
        }
    }

    public void finishPlaying(Player p){
        if (!isPlayersTurn(p)) {
            return;
        }

        if (isPlayer1Turn) {
            isPlayer1Turn = false;
        } else {
            startRevealPhase();
        }
    }


    public void nextTurn(){

        player1.incrementMaxenergy();
        player2.incrementMaxenergy();
        startTurn();
    }

    private void startTurn(){
        isPlayer1Turn = true;
        player1.refillEnergy();
        player2.refillEnergy();
        player1.drawCard();
        player2.drawCard();
        cardsPlayedThisRound.clear();
        game.getGameStats().onNewRound();
        roundNumber++;
    }

    public Card peekNextReveal() {
        if (!revealing) return null;
        if (revealIndex < 0 || revealIndex >= cardsPlayedThisRound.size()) return null;
        return cardsPlayedThisRound.get(revealIndex);
    }

}
