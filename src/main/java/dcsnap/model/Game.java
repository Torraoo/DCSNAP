package dcsnap.model;

import dcsnap.model.Deck;
import dcsnap.PlayResult;
import dcsnap.ability.TriggerType;
import dcsnap.stats.GameStats;

import java.util.List;

public class Game {
    private final Player player1;
    private final Player player2;
    private final GameStats gameStats = new GameStats();
    Board board;
    TurnManager turnManager;

    public Game() {
        player1 = new Player("Player1");
        player2 = new Player("Player2");
        turnManager = new TurnManager(this);
        this.board = new Board(
                new Location("left",  player1, player2),
                new Location("middle",player1, player2),
                new Location("right", player1, player2)
        );
        turnManager.startGame();
    }

    public Game(Player p1, Player p2) {
        player1 = p1;
        player2 = p2;
        turnManager = new TurnManager(this);
        this.board = new Board(
                new Location("left",  player1, player2),
                new Location("middle",player1, player2),
                new Location("right", player1, player2)
        );
        turnManager.startGame();
    }

    public GameStats getGameStats() {
        return gameStats;
    }

    public Board getBoard() {
        return board;
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }

    public Player getOwnerof(Card card) {

        // BOARD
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

    public PlayResult tryPlayCard(int handIndex, int locationIndex) {

        Player current = turnManager.getCurrentPlayer();

        if (handIndex < 0 || handIndex >= current.getHand().size()) {
            return PlayResult.INVALID;
        }
        if (locationIndex < 0 || locationIndex > 2) {
            return PlayResult.INVALID;
        }

        Location location = board.getLocation(locationIndex);
        Card card = current.getHand().get(handIndex);

        // energia
        if (current.getCurrentenergy() < card.getCost()) {
            return PlayResult.NOT_ENOUGH_ENERGY;
        }

        // tentar jogar na localização
        boolean played = location.playCard(current, card);
        if (!played) {
            return PlayResult.LOCATION_FULL;
        }

        // remove da mão e paga energia
        current.getHand().remove(handIndex);
        current.currentenergy -= card.getCost();

        // registar para a reveal stage
        turnManager.cardPlayed(card);

        return PlayResult.SUCCESS;
    }


    public void playCardFromHand(int handIndex, int locationIndex) {
        tryPlayCard(handIndex, locationIndex);
    }

    public void finishPlaying() {
        turnManager.finishPlaying(turnManager.getCurrentPlayer());
    }

    public void setupGame(Deck deck1, Deck deck2) {
        player1.setDeck(deck1);
        player2.setDeck(deck2);
        player1.shuffleDeck();
        player2.shuffleDeck();
        for (int i = 0; i < 3; i++) {
            player1.drawCard();
            player2.drawCard();
        }
    }

    public void setupGame() {
        Deck d = DeckFactory.createSpeedstersDeck();
        setupGame(d, d);
    }

    public boolean isRevealing() {
        return turnManager.isRevealing();
    }


    public void recalculateOngoing() {

        for (Card c : board.getAllCards()) {
            c.resetOngoing();
        }

        for (Card c : board.getAllCards()) {
            c.activate(this, TriggerType.ON_GOING);
        }

    }


    public void nextReveal() {
        turnManager.revealNext();
        recalculateOngoing();
    }

    public boolean isFinished() {
        return turnManager.getRoundNumber() > turnManager.getMaxround();
    }

    public Player getWinner() {
        return board.getWinner(player1, player2);
    }
}
