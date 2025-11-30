package dcsnap.ability.effect;

import dcsnap.ability.ChangeType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class ChangePlayerMaxEnergyEffectTest {

    private Game game;
    private Card source;
    private Player target;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Player.class);
        when(target.getMaxenergy()).thenReturn(3);
    }

    @Test
    void activate_AddType_IncrementsMaxEnergy(){
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.ADD, 2);
        effect.activate(game, source, target);
        verify(target).setMaxenergy(5);

        // Verifica se a energia máxima do jogador alvo é aumentada corretamente com ADD.
    }

    @Test
    void activate_MultiplyType_MultipliesMaxEnergy(){
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.MULTIPLY, 2);
        effect.activate(game, source, target);
        verify(target).setMaxenergy(6);

        // Verifica se a energia máxima do jogador alvo é multiplicada corretamente com MULTIPLY.
    }

    @Test
    void activate_MultiplyType_MultipliesByZero(){
        when(target.getMaxenergy()).thenReturn(5);
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.MULTIPLY, 0);
        effect.activate(game, source, target);
        verify(target).setMaxenergy(0);

        // Verifica se a multiplicação por zero resulta em 0 MaxEnergy.
    }

    @Test
    void activate_MultiplyType_MultipliesByOne(){
        when(target.getMaxenergy()).thenReturn(5);
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.MULTIPLY, 1);
        effect.activate(game, source, target);
        verify(target).setMaxenergy(5);

        // Verifica se a multiplicação por um não altera o MaxEnergy.
    }

    @Test
    void activate_SetType_SetsMaxEnergy(){
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.SET, 5);
        effect.activate(game, source, target);
        verify(target).setMaxenergy(5);

        // Verifica se a energia máxima do jogador alvo é definida corretamente com SET.
    }

    @Test
    void activate_NonPlayerTarget_DoesNothing(){
        Target nonPlayerTarget = mock(Target.class);
        ChangePlayerMaxEnergyEffect effect = new ChangePlayerMaxEnergyEffect(ChangeType.ADD, 1);
        effect.activate(game, source, nonPlayerTarget);
        verify(target, never()).setMaxenergy(anyInt());

        // Verifica se nada acontece se o alvo não for um Player.
    }
}