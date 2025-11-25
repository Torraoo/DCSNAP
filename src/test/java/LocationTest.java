import dcsnap.Card;
import dcsnap.Game;
import dcsnap.Location;
import dcsnap.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class LocationTest {

    private Location location;
    private Player p1;
    private Player p2;
    private Game game;

    @BeforeEach
    void setUp(){
        p1 = mock(Player.class);
        p2 = mock(Player.class);
        game = mock(Game.class);
        location = new Location("Stark Tower", p1, p2);
    }

    @Test
    void testInitialization(){
        assertEquals("Stark Tower", location.getName());

        assertNotNull(location.getCards(p1), "dcsnap.Player 1 dcsnap.Card list shouldn´t be NULL");
        assertNotNull(location.getCards(p2), "dcsnap.Player 2 dcsnap.Card list shouldn´t be NULL");
        assertTrue(location.getCards(p1).isEmpty(), "dcsnap.Player 1 should start with 0 cards");
        assertTrue(location.getCards(p2).isEmpty(), "dcsnap.Player 2 should start with 0 cards");
        //verifica se o nome está correto e se as cartas de cada jogador não são nulas e/ou se ambos começam com 0 cartas;

    }

    @Test
    void testPlayCardSuccess (){
        Card card = mock(Card.class);
        location.playCard(p1, card, game);

        List<Card> p1Cards = location.getCards(p1);
        assertEquals(1, p1Cards.size());
        assertEquals(card, p1Cards.get(0));
        //Verifica se após jogar uma carta esta foi adicionada à devida localização
    }

    @Test
    void testMaxCardsLimit(){
        Card c1 = mock(Card.class);
        Card c2 = mock(Card.class);
        Card c3 = mock(Card.class);
        Card c4 = mock(Card.class);
        Card c5 = mock(Card.class);

        location.playCard(p1, c1, game);
        location.playCard(p1, c2, game);
        location.playCard(p1, c3, game);
        location.playCard(p1, c4, game);

        assertEquals(4, location.getCards(p1).size());
        location.playCard(p1, c5, game);
        assertEquals(4, location.getCards(p1).size());
        assertFalse(location.getCards(p1).contains(c5));
        // Após adicionar 4 cartas a uma localização verifica se ao adicionar a 5ta carta a adição é ignorada
    }

    @Test
    void testPlayerIsolation(){
        Card card = mock(Card.class);

        location.playCard(p1, card, game);
        assertEquals(1, location.getCards(p1).size());
        assertTrue(location.getCards(p2).isEmpty(), "dcsnap.Player 2 list should remain empty");
        //Testa se o p1 jogou a carta e se as cartas jogadas de p2 continuam a ser 0 após ter sido jogada a carta de p1
    }
}