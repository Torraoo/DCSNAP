package dcsnap.ability.targeting;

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
        List<Card> myCards = List.of(cardA, cardB, source);
        when(board.getCards(owner)).thenReturn(myCards);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(3, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
        assertEquals(source, targets.get(2));
        //Verifica se todas as cartas do owner foram selecionads (estão na lista targets)
    }

}
