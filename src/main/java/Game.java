public class Game {
    private final Player player1;
    private final Player player2;
    //  Board (To-add)
    TurnManager turnManager;
    public Game(){
        player1 = new Player("Player1");
        player2 = new Player("Player2");
        turnManager = new TurnManager(this);
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }


}
