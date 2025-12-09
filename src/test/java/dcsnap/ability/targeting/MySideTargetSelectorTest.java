package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.MySideTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MySideTargetSelectorTest {

    private Game game;
    private Card source;
    private Player owner;
    private Board board;
    private MySideTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        owner = mock(Player.class);
        board = mock(Board.class);
        selector = new MySideTargetSelector();

        when(game.getBoard()).thenReturn(board);
        when(game.getOwnerof(source)).thenReturn(owner);
    }

    @Test
    void SelectAllOfMyCards(){
        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        List<Card> myCards = List.of(cardA, cardB);
        when(board.getCards(owner)).thenReturn(myCards);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(2, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
        //Verifica se todas as cartas do owner foram selecionads (estão na lista targets)
    }

    @Test
    void selectNoOwnerCardsOnBoard() {
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(0, targets.size());
        verify(board, never()).getCards(any());
        //caso o owner não tenha cartas jogadas, então verifica se as cartas selecionadas são 0

    }
}
