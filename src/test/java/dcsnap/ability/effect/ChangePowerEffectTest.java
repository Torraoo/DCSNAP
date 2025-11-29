package dcsnap.ability.effect;

import dcsnap.ability.ChangeType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class ChangePowerEffectTest {

    private Game game;
    private Card source;
    private Card target;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
    }

    @Test
    void setPowerEffect() {
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.SET, 10);
        effect.activate(game, source, target);
        verify(target).setPower(10);
        //Verifica se o set funciona
    }

    @Test
    void addPowerEffect() {
        when(target.getPower()).thenReturn(5);
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.ADD, 3);
        effect.activate(game, source, target);
        verify(target).setPower(8);
        //Verifica se uma carta inicialmente com power 5, após o efeito do tipo ADD com amount 3 fica com power igual a 8;
    }

    @Test
    void multiplyPowerEffect() {
        when(target.getPower()).thenReturn(5);
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.MULTIPLY, 4);
        effect.activate(game, source, target);
        verify(target).setPower(20);
        //Verifica se uma carta inicialmente com power 5, após o efeito do tipo MULTIPLY com amount 4 fica com power igual a 20;
    }
}