package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.OpponentHandTargetSelector;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OpponentHandTargetSelectorTest {

    private Game game;
    private Card source;
    private Player p1;
    private Player p2;
    private OpponentHandTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        selector = new OpponentHandTargetSelector();

        p1 = mock(Player.class);
        p2 = mock(Player.class);

        when(game.getPlayer1()).thenReturn(p1);
        when(game.getPlayer2()).thenReturn(p2);
    }

    @Test
    void selectTargets_OwnerIsPlayer1_SelectsPlayer2Hand() {
        when(game.getOwnerof(source)).thenReturn(p1);
        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        List<Card> opponentHand = List.of(cardA, cardB);
        when(p2.getHand()).thenReturn(opponentHand);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(2, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
        verify(p1, never()).getHand();

        // Se o player1 for o owner verifica se só as cartas na mão do player2 foram selecionadas.
    }

    @Test
    void selectTargets_OwnerIsPlayer2_SelectsPlayer1Hand() {
        when(game.getOwnerof(source)).thenReturn(p2);
        Card cardA = mock(Card.class);
        List<Card> opponentHand = List.of(cardA);
        when(p1.getHand()).thenReturn(opponentHand);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(cardA, targets.get(0));
        verify(p2, never()).getHand();

        // Se o player2 for o owner verifica se só as cartas na mão do player1 foram selecionadas.
    }

    @Test
    void selectTargets_NoOwner_ReturnsEmptyList() {
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(0, targets.size());
        verify(p1, never()).getHand();
        verify(p2, never()).getHand();

        // Testa quando a carta não é de ninguem
    }
}