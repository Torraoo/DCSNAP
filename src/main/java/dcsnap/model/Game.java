package dcsnap.model;

import java.util.List;

public class Game {
    private final Player player1;
    private final Player player2;
    Board board;
    TurnManager turnManager;
    public Game(){
        player1 = new Player("Player1");
        player2 = new Player("Player2");
        turnManager = new TurnManager(this);
        this.board = new Board(new Location("left",player1,player2),
                new Location("middle",player1,player2),
                new Location("right",player1,player2));
        turnManager.startGame();
    }

    public Game(Player p1,Player p2){
        player1 = p1;
        player2 = p2;
        turnManager = new TurnManager(this);
        this.board = new Board(new Location("left",player1,player2),
                new Location("middle",player1,player2),
                new Location("right",player1,player2));
        turnManager.startGame();
    }

    public Board getBoard(){
        return board;
    }

    public TurnManager getTurnManager(){
        return turnManager;
    }


    public Player getOwnerof(Card card) {

        //  BOARD
        if (board != null) {
            for (Player p : List.of(player1, player2)) {
                List<Card> cardsOnBoard = board.getCards(p);
                if (cardsOnBoard != null && cardsOnBoard.contains(card)) {
                    return p;
                }
            }
        }

        // HAND
        for (Player p : List.of(player1, player2)) {
            if (p.getHand().contains(card)) {
                return p;
            }
        }

        // DECK
        for (Player p : List.of(player1, player2)) {
            if (p.getDeck().contains(card)) {
                return p;
            }
        }

        return null;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public void finishPlaying() {
        turnManager.finishPlaying(turnManager.getCurrentPlayer());
    }

    public void playCardFromHand(int handIndex, int locationIndex) {

        Player current = turnManager.getCurrentPlayer();
        Location location = board.getLocation(locationIndex);

        // Check if hand index is valid
        if (handIndex < 0 || handIndex >= current.getHand().size()) {
            System.out.println("Invalid hand index.");
            return;
        }

        Card card = current.getHand().get(handIndex);

        // Check energy
        if (current.getCurrentenergy() < card.getCost()) {
            System.out.println("Not enough energy to play this card.");
            return;
        }

        // Try to play card at the location
        boolean played = location.playCard(current, card);

        if (!played) {
            System.out.println("Location is full.");
            return;
        }

        current.getHand().remove(handIndex);

        // Pay energy
        current.currentenergy -= card.getCost();

        // Register card to reveal at end of round
        turnManager.cardPlayed(card);

        System.out.println("Card played successfully.");
    }

    public void setupGame() {

       player1.getDeck().addAll(DeckFactory.createTestDeck());
       player2.getDeck().addAll(DeckFactory.createTestDeck());
        player1.shuffleDeck();
        player2.shuffleDeck();
        for (int i = 0; i < 3; i++) {
            player1.drawCard();
            player2.drawCard();
        }
    }


    public boolean isRevealing() {
        return turnManager.isRevealing();
    }

    public void nextReveal() {
        turnManager.revealNext();
    }


    public boolean isFinished() {
        return turnManager.getRoundNumber()> turnManager.getMaxround();
    }

    public Player getWinner(){
        return board.getWinner(player1,player2);
    }

}
