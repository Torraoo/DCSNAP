package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.OpponentSideTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class OpponentSideTargetSelectorTest {

    private Game game;
    private Card source;
    private Player p1;
    private Player p2;
    private Board board;
    private OpponentSideTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        board = mock(Board.class);
        selector = new OpponentSideTargetSelector();
        p1 = new Player("Player 1");
        p2 = new Player("Player 2");

        when(game.getPlayer1()).thenReturn(p1);
        when(game.getPlayer2()).thenReturn(p2);
        when(game.getBoard()).thenReturn(board);
    }

    @Test
    void SelectOpponentPlayer1Target(){
        when(game.getOwnerof(source)).thenReturn(p2);

        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        List<Card> opponentCards = List.of(cardA, cardB);
        when(board.getCards(p1)).thenReturn(opponentCards);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(2, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
    }

    @Test
    void SelectOpponentPlayer2Target(){
        when(game.getOwnerof(source)).thenReturn(p1);

        Card cardC = mock(Card.class);
        List<Card> opponentCards = List.of(cardC);
        when(board.getCards(p2)).thenReturn(opponentCards);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(cardC, targets.get(0));
    }
}
