package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.AllCardsTargetSelector;
import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AllCardsTargetSelectorTest {

    private Game game;
    private Card source;
    private Board board;
    private AllCardsTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        board = mock(Board.class);
        selector = new AllCardsTargetSelector();
        when(game.getBoard()).thenReturn(board);
    }

    @Test
    void SelectAllCardsInBoard(){
        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        List<Card> allCards = List.of(cardA, cardB, source);
        when(board.getAllCards()).thenReturn(allCards);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(3, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
        assertEquals(source, targets.get(2));
        //Verifica se todas as cartas do jogo foram selecionads (estão na lista targets)
    }

    @Test
    void SelectNoCardsOnBoard(){
        when(board.getAllCards()).thenReturn(List.of());

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(0, targets.size());
        //caso o board esteja vazio, então verifica se as cartas selecionadas são 0
    }

}
