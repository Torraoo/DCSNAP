package dcsnap.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PlayerTest {

    private Player player;
    private static final int MAX_HAND = 7;

    @BeforeEach
    void setUp(){
        player  = new Player("Tony Stark");
    }

    @Test
    void testInitialization(){
        assertEquals("Tony Stark", player.getName());
        assertEquals(1, player.getMaxenergy());
        assertEquals(1, player.getCurrentenergy());
        assertTrue(player.getHand().isEmpty());
        assertTrue(player.getDeck().isEmpty());

        // Verifica se o jogador é inicializado corretamente com nome, energia e mãos/decks vazios.
    }

    @Test
    void testDrawCardSuccess(){
        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        player.getDeck().add(cardA);
        player.getDeck().add(cardB);

        assertTrue(player.drawCard());
        assertEquals(1, player.getHand().size());
        assertEquals(cardA, player.getHand().get(0));
        assertEquals(1, player.getDeck().size());
        assertEquals(cardB, player.getDeck().get(0));

        // Verifica se uma carta é tirada do topo do deck e adicionada à mão.
    }

    @Test
    void testDrawCardEmptyDeck(){
        assertFalse(player.drawCard());
        assertTrue(player.getHand().isEmpty());

        // Verifica se a função retorna false e a mão permanece vazia se o deck estiver vazio.
    }

    @Test
    void testDrawCardFullHand(){
        Card cardDeck = mock(Card.class);
        player.getDeck().add(cardDeck);

        for (int i = 0; i < MAX_HAND; i++) {
            player.getHand().add(mock(Card.class));
        }
        assertEquals(MAX_HAND, player.getHand().size());

        assertFalse(player.drawCard());
        assertEquals(MAX_HAND, player.getHand().size());
        assertEquals(1, player.getDeck().size());

        // Verifica se a carta não é tirada se a mão estiver cheia, retornando false.
    }

    @Test
    void testAddToHandSuccess(){
        Card card = mock(Card.class);
        assertTrue(player.addToHand(card));
        assertEquals(1, player.getHand().size());

        // Verifica se a carta é adicionada à mão quando há espaço.
    }

    @Test
    void testAddToHandFull(){
        Card cardB = mock(Card.class);

        for (int i = 0; i < MAX_HAND; i++) {
            player.getHand().add(mock(Card.class));
        }

        assertFalse(player.addToHand(cardB));
        assertEquals(MAX_HAND, player.getHand().size());

        // Verifica se a carta não é adicionada e retorna falso quando a mão está cheia.
    }

    @Test
    void testRefillEnergy(){
        player.setMaxenergy(5);
        try {
            java.lang.reflect.Field field = Player.class.getDeclaredField("currentenergy");
            field.setAccessible(true);
            field.set(player, 1);
        } catch (Exception e) {
            fail("Erro ao acessar campo currentenergy para teste.");
        }

        player.refillEnergy();
        assertEquals(5, player.getCurrentenergy());

        // Verifica se a energia atual é reabastecida para a energia máxima.
    }

    @Test
    void testIncrementMaxEnergy(){
        player.setMaxenergy(3);
        player.incrementMaxenergy();
        assertEquals(4, player.getMaxenergy());

        // Verifica se a energia máxima é incrementada em 1.
    }

    @Test
    void testAddToHand_BoundaryConditions() {
        for (int i = 0; i < MAX_HAND - 1; i++) {
            player.addToHand(mock(Card.class));
        }

        boolean added7 = player.addToHand(mock(Card.class));
        assertTrue(added7);
        assertEquals(7, player.getHand().size());

        boolean added8 = player.addToHand(mock(Card.class));
        assertFalse(added8);
        assertEquals(7, player.getHand().size());

        // Testa os limites exatos da mão (6->7 sucesso, 7->8 falha).
    }
}