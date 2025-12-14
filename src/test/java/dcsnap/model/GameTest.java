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
    void getOwnerof_CardInPlayer2Deck() {
        Card cardInDeck = new Card("DeckCard", "", 1, 1, Ability.NO_ABILITY);
        p2.getDeck().add(cardInDeck);

        assertEquals(p2, game.getOwnerof(cardInDeck));

        // Verifica se a carta é encontrada se estiver no Deck (cobre o loop final do método).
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
        assertEquals(PlayResult.INVALID, game.tryPlayCard(-1, 1));

        p1.getHand().add(card);
        assertEquals(PlayResult.INVALID, game.tryPlayCard(1, 1));

        verify(turnManager, never()).cardPlayed(any());

        // Verifica se retorna INVALID quando o índice da mão é inválido.
    }


    @Test
    void tryPlayCard_InvalidLocationIndex() {
        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        assertEquals(PlayResult.INVALID, game.tryPlayCard(0, -1));
        assertEquals(PlayResult.INVALID, game.tryPlayCard(0, 3));
        verify(turnManager, never()).cardPlayed(any());

        // Verifica se retorna INVALID quando o índice da localização é inválido.
    }

    @Test
    void tryPlayCard_Success() throws Exception {
        int initialEnergy = 5;
        int cardCost = 3;
        int expectedEnergy = initialEnergy - cardCost;
        setPlayerEnergy(p1, initialEnergy);
        p1.getHand().add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);
        when(mockLocation.playCard(p1, card)).thenReturn(true);

        assertEquals(PlayResult.SUCCESS, game.tryPlayCard(0, 1));
        assertTrue(p1.getHand().isEmpty());
        assertEquals(expectedEnergy, getPlayerEnergy(p1));
        verify(turnManager).cardPlayed(card);

        // Verifica sucesso ao jogar carta: energia gasta, carta removida e registada no TurnManager.
    }

    @Test
    void tryPlayCard_NotEnoughEnergy() throws Exception {
        int initialEnergy = 2;
        int cardCost = 3;
        setPlayerEnergy(p1, initialEnergy);
        p1.getHand().add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);

        assertEquals(PlayResult.NOT_ENOUGH_ENERGY, game.tryPlayCard(0, 1));
        assertEquals(1, p1.getHand().size());
        assertEquals(initialEnergy, getPlayerEnergy(p1));

        // Verifica falha se não houver energia suficiente.
    }

    @Test
    void tryPlayCard_LocationFull() throws Exception {
        int initialEnergy = 5;
        int cardCost = 1;
        setPlayerEnergy(p1, initialEnergy);
        p1.getHand().add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cardCost);
        when(mockLocation.playCard(p1, card)).thenReturn(false);

        assertEquals(PlayResult.LOCATION_FULL, game.tryPlayCard(0, 1));
        assertEquals(1, p1.getHand().size());
        assertEquals(initialEnergy, getPlayerEnergy(p1));

        // Verifica falha se a localização estiver cheia.
    }

    @Test
    void setupGame_InitializesDecksAndHands() {
        Game realGame = new Game();
        realGame.setupGame();

        assertEquals(3, realGame.getPlayer1().getHand().size());
        assertEquals(3, realGame.getPlayer2().getHand().size());
        assertEquals(9, realGame.getPlayer1().getDeck().size());
        assertEquals(9, realGame.getPlayer2().getDeck().size());

        // Verifica se o setup inicializa corretamente mãos (3 cartas) e decks (9 cartas restantes).
    }

    @Test
    void finishPlaying_DelegatesToTurnManager(){
        game.finishPlaying();
        verify(turnManager).finishPlaying(p1);

        // Verifica delegação para TurnManager.
    }

    @Test
    void isFinished_DelegatesToTurnManager(){
        when(turnManager.getRoundNumber()).thenReturn(7);
        when(turnManager.getMaxround()).thenReturn(6);
        assertTrue(game.isFinished());

        // Verifica condição de fim de jogo.
    }

    @Test
    void tryPlayCard_ExactEnergy() throws Exception {
        int cost = 3;
        setPlayerEnergy(p1, cost);
        p1.getHand().add(card);

        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cost);
        when(mockLocation.playCard(p1, card)).thenReturn(true);

        assertEquals(PlayResult.SUCCESS, game.tryPlayCard(0, 1));
        assertEquals(0, getPlayerEnergy(p1));

        // Teste de fronteira: jogar com energia exata.
    }

    @Test
    void tryPlayCard_JustNotEnoughEnergy() throws Exception {
        int cost = 3;
        setPlayerEnergy(p1, cost - 1);
        p1.getHand().add(card);
        when(turnManager.getCurrentPlayer()).thenReturn(p1);
        when(card.getCost()).thenReturn(cost);

        assertEquals(PlayResult.NOT_ENOUGH_ENERGY, game.tryPlayCard(0, 1));

        // Teste de fronteira: 1 de energia a menos que o necessário.
    }
}