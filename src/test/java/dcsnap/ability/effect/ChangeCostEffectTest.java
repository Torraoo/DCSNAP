
package dcsnap.ability.effect;
import dcsnap.ability.ChangeType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class ChangeCostEffectTest {

    private Game game;
    private Card source;
    private Card target;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
    }

    @Test
    void addCostEffect(){
        when(target.getCost()).thenReturn(3);
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.ADD, 1);
        effect.activate(game, source, target);
        verify(target).setCost(4);
    }

    @Test
    void multiplyCostEffect(){
        when (target.getCost()).thenReturn(2);
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.MULTIPLY, 3);
        effect.activate(game, source, target);
        verify(target).setCost(6);
    }

    @Test
    void setCostEffectMin(){
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.SET, -5);
        effect.activate(game, source, target);
        verify(target).setCost(0);
        //Se o custo for negativo deve colocar o seu valor a 0, uma vez que não há custos negativos
    }

    @Test
    void setCostEffectMax(){
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.SET, 9);
        effect.activate(game, source, target);
        verify(target).setCost(6);
        //Se o custo for maior que 6 deve colocar o seu valor a 6, uma vez que osse é o valor máximo permitido
    }

    @Test
    void setCostEffectAddMax(){
        when(target.getCost()).thenReturn(4);
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.ADD, 5);
        effect.activate(game, source, target);
        verify(target).setCost(6);
    }

    @Test
    void setCostEffectMulMax(){
        when(target.getCost()).thenReturn(2);
        ChangeCostEffect effect = new ChangeCostEffect(ChangeType.MULTIPLY, 5);
        effect.activate(game, source, target);
        verify(target).setCost(6);
    }

}
