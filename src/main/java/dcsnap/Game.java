package dcsnap;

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
    }

    public Game(Player p1,Player p2){
        player1 = p1;
        player2 = p2;
        turnManager = new TurnManager(this);
    }

    public Board getBoard(){
        return board;
    }

    public TurnManager turnManager(){
        return turnManager;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }



}
