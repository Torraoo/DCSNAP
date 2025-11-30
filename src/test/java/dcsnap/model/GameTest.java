package dcsnap.model;

import dcsnap.PlayResult;
import dcsnap.ability.Ability;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameTest {

    private Game game;
    private Player p1;
    private Player p2;
    private Card card;
    private Board board;
    private TurnManager turnManager;
    private Location mockLocation;
    private Field currentEnergyField;

    @BeforeEach
    void setUp() throws NoSuchFieldException {
        p1 = new Player("Player1");
        p2 = new Player("Player2");
        game = new Game(p1, p2);
        board = mock(Board.class);
        turnManager = mock(TurnManager.class);
        card = mock(Card.class);
        mockLocation = mock(Location.class);

        currentEnergyField = Player.class.getDeclaredField("currentenergy");
        currentEnergyField.setAccessible(true);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);

        try {
            Field boardField = Game.class.getDeclaredField("board");
            boardField.setAccessible(true);
            boardField.set(game, board);

            Field tmField = Game.class.getDeclaredField("turnManager");
            tmField.setAccessible(true);
            tmField.set(game, turnManager);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao configurar mocks de dependência no Game", e);
        }

        when(board.getLocation(anyInt())).thenReturn(mockLocation);
    }

    private void setPlayerEnergy(Player player, int energy) throws IllegalAccessException {
        currentEnergyField.set(player, energy);
    }

    private int getPlayerEnergy(Player player) throws IllegalAccessException {
        return (int) currentEnergyField.get(player);
    }
    // Método auxiliar para definir e obter a energia respetivamente


    @Test
    void getOwnerof_CardInPlayer1Hand(){
        Card cardOwner = new Card("TestCard", "", 1, 1, Ability.NO_ABILITY);
        p1.getHand().add(cardOwner);

        assertEquals(p1, game.getOwnerof(cardOwner));

        // Verifica se a carta é reconhecida como sendo do Player 1 se estiver na sua mão.
    }

    @Test
    void getOwnerof_CardInPlayer2Board(){
        Card cardOwner = new Card("TestCard", "", 1, 1, List.of());
        List<Card> p2Cards = List.of(cardOwner);
        when(board.getCards(p2)).thenReturn(p2Cards);

        assertEquals(p2, game.getOwnerof(cardOwner));

        // Verifica se a carta é reconhecida como sendo do Player 2 se estiver no seu lado do board.
    }

    @Test
    void getOwnerof_CardNotFound(){
        when(board.getCards(p1)).thenReturn(List.of());
        when(board.getCards(p2)).thenReturn(List.of());

        assertNull(game.getOwnerof(card));

        // Verifica se retorna null se a carta não for de nenhum player.
    }

    @Test
    void tryPlayCard_InvalidHandIndex() {
        when(turnManager.getCurrentPlayer()).thenReturn(p1);

        PlayResult resultNegative = game.tryPlayCard(-1, 1);
        assertEquals(PlayResult.INVALID, resultNegative);

        p1.getHand().add(card);
        PlayResult resultOOB = game.tryPlayCard(1, 1);
        assertEquals(PlayResult.INVALID, resultOOB);

        verify(turnManager, never()).cardPlayed(any());

        // Verifica se retorna INVALID quando o índice da mão é inválido e se nada ocorreu no turnManager
    }

    @Test
    void tryPlayCard_InvalidLocationIndex() {
        when(turnManager.getCurrentPlayer()).thenReturn(p1);

        PlayResult resultNegative = game.tryPlayCard(0, -1);
        assertEquals(PlayResult.INVALID, resultNegative);

        PlayResult resultOOB = game.tryPlayCard(0, 3);
        assertEquals(PlayResult.INVALID, resultOOB);

        verify(turnManager, never()).cardPlayed(any());

        // Verifica se retorna INVALID quando o índice da localização é inválido e, desta forma, se nada ocorreu no turnManager
    }

    @Test
    void tryPlayCard_Success() throws Exception {
        int initialEnergy = 5;
        int cardCost = 3;
        int expectedEnergy = initialEnergy - cardCost;
        setPlayerEnergy(p1, initialEnergy);

        List<Card> hand = p1.getHand();
        hand.add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);
        when(mockLocation.playCard(p1, card)).thenReturn(true);

        PlayResult result = game.tryPlayCard(0, 1);

        assertEquals(PlayResult.SUCCESS, result);
        assertTrue(hand.isEmpty());
        assertEquals(expectedEnergy, getPlayerEnergy(p1));

        verify(turnManager).cardPlayed(card);

        // Verifica a dedução de energia, assim como, o sucesso ao jogar uma carta: custo pago, carta removida da mão, e registada.
    }

    @Test
    void tryPlayCard_NotEnoughEnergy() throws Exception {
        int initialEnergy = 2;
        int cardCost = 3;
        setPlayerEnergy(p1, initialEnergy);

        List<Card> hand = p1.getHand();
        hand.add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);

        PlayResult result = game.tryPlayCard(0, 1);

        assertEquals(PlayResult.NOT_ENOUGH_ENERGY, result);
        assertEquals(1, hand.size());
        assertEquals(initialEnergy, getPlayerEnergy(p1));
        verify(turnManager, never()).cardPlayed(any());

        // Verifica se falha ao jogar a carta se não houver energia suficiente.
    }

    @Test
    void tryPlayCard_LocationFull() throws Exception {
        int initialEnergy = 5;
        int cardCost = 1;
        setPlayerEnergy(p1, initialEnergy);

        List<Card> hand = p1.getHand();
        hand.add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);
        when(mockLocation.playCard(p1, card)).thenReturn(false); // Localização cheia

        PlayResult result = game.tryPlayCard(0, 1);

        assertEquals(PlayResult.LOCATION_FULL, result);
        assertEquals(1, hand.size());
        assertEquals(initialEnergy, getPlayerEnergy(p1)); // Energy should be unchanged
        verify(turnManager, never()).cardPlayed(any());

        // Verifica se falha ao jogar a carta se a localização estiver cheia.
    }

    @Test
    void setupGame_InitializesDecksAndHands() {
        Game realGame = new Game();

        realGame.setupGame();

        Player p1 = realGame.getPlayer1();
        Player p2 = realGame.getPlayer2();

        assertEquals(3, p1.getHand().size());
        assertEquals(3, p2.getHand().size());

        assertEquals(9, p1.getDeck().size());
        assertEquals(9, p2.getDeck().size());
        // Verifica se o deck foi preenchido (Deck de teste tem 12, menos 3 = 9)
    }

    @Test
    void finishPlaying_DelegatesToTurnManager(){
        game.finishPlaying();
        verify(turnManager).finishPlaying(p1);

        // Verifica se o método finishPlaying encaminha para o TurnManager com o Player 1.
    }

    @Test
    void isFinished_DelegatesToTurnManager(){
        when(turnManager.getRoundNumber()).thenReturn(7);
        when(turnManager.getMaxround()).thenReturn(6);

        assertTrue(game.isFinished());

        // Verifica se o jogo é considerado terminado se o número da ronda for superior ao máximo.
    }
}