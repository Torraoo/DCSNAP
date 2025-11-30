package dcsnap.ability.effect;

import dcsnap.ability.ChangeType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class ChangePowerForEachEffectTest {

    private Game game;
    private Card source;
    private Target target;
    private final int INITIAL_POWER = 5;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Target.class);

        when(source.getPower()).thenReturn(INITIAL_POWER);
    }

    @Test
    void activate_AddType_IncrementsSourcePower(){
        ChangePowerForEachEffect effect = new ChangePowerForEachEffect(ChangeType.ADD, 3);
        effect.activate(game, source, target);
        verify(source).setPower(INITIAL_POWER + 3);

        // Verifica se o poder da carta source é adicionado do amount.
    }

    @Test
    void activate_MultiplyType_MultipliesSourcePower(){
        ChangePowerForEachEffect effect = new ChangePowerForEachEffect(ChangeType.MULTIPLY, 2);
        effect.activate(game, source, target);
        verify(source).setPower(INITIAL_POWER * 2);

        // Verifica se o poder da carta source é multiplicado pelo amount.
    }

    @Test
    void activate_SetType_SetsSourcePower(){
        ChangePowerForEachEffect effect = new ChangePowerForEachEffect(ChangeType.SET, 10);
        effect.activate(game, source, target);
        verify(source).setPower(10);

        // Verifica se o poder da carta source é definido para o amount.
    }
}