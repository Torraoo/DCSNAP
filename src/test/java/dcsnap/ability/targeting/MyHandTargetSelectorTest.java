package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.MyHandTargetSelector;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MyHandTargetSelectorTest {

    private Game game;
    private Card source;
    private Player owner;
    private MyHandTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        owner = mock(Player.class);
        selector = new MyHandTargetSelector();

        when(game.getOwnerof(source)).thenReturn(owner);
    }

    @Test
    void selectTargets_SelectsAllCardsInOwnersHand(){
        Card cardA = mock(Card.class);
        Card cardB = mock(Card.class);
        List<Card> myCardsInHand = List.of(cardA, cardB);
        when(owner.getHand()).thenReturn(myCardsInHand);
        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(2, targets.size());
        assertEquals(cardA, targets.get(0));
        assertEquals(cardB, targets.get(1));
        // Verifica se as cartas na mão do Owner foram selecionadas.
    }

    @Test
    void selectTargets_NoOwner_ReturnsEmptyList() {
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(0, targets.size());
        verify(owner, never()).getHand();
        // Caso o owner não seja encontrado, a lista deve ser vazia.
    }
}