package dcsnap.ability;

import dcsnap.ability.effect.ChangePowerEffect;
import dcsnap.ability.effect.Effect;
import dcsnap.ability.targeting.condition.TargetCondition;
import dcsnap.ability.targeting.filter.TargetFilter;
import dcsnap.ability.targeting.selector.TargetSelector;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AbilityTest {

    private Game game;
    private Card source;
    private Effect effect;
    private TargetSelector selector;
    private TargetCondition condition;
    private Ability ability;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        effect = mock(Effect.class);
        selector = mock(TargetSelector.class);
        condition = mock(TargetCondition.class);
        ability = new Ability(effect, selector, condition, null, null);
    }

    @Test
    void constructor_NullArguments_UsesDefaults() {
        Ability defaultAbility = new Ability(null, null, null, null, null);

        assertNotNull(defaultAbility.getEffect());
        assertTrue(defaultAbility.getEffect() instanceof ChangePowerEffect);
        assertEquals(TriggerType.ON_REVEAL, defaultAbility.getTriggerType());

        // Verifica se passar null no construtor resulta nos objetos padrão (defensive coding).
    }

    @Test
    void constructor_ValidArguments_UsesProvided() {
        TargetFilter filter = mock(TargetFilter.class);
        TriggerType trigger = TriggerType.ON_DESTROY;

        Ability customAbility = new Ability(effect, selector, condition, filter, trigger);

        assertEquals(effect, customAbility.getEffect());
        assertEquals(trigger, customAbility.getTriggerType());

        // Verifica se passar argumentos válidos substitui os padrões.
    }

    @Test
    void activate_EffectIsCalledForMatchingTarget() {
        Target targetA = mock(Target.class);
        Target targetB = mock(Target.class);

        when(selector.selectTargets(game, source)).thenReturn(List.of(targetA, targetB));
        when(condition.matches(game, source, targetA)).thenReturn(true);
        when(condition.matches(game, source, targetB)).thenReturn(false);

        ability.activate(game, source);

        verify(effect, times(1)).activate(game, source, targetA);
        verify(effect, never()).activate(game, source, targetB);

        // Verifica se o efeito é ativado apenas para os alvos que satisfazem a condição.
    }

    @Test
    void activate_NoTargets_EffectIsNotCalled() {
        when(selector.selectTargets(game, source)).thenReturn(List.of());

        ability.activate(game, source);

        verify(effect, never()).activate(any(), any(), any());

        // Verifica se o efeito não é chamado se não houver alvos.
    }

    @Test
    void activate_WrongTriggerType_DoesNothing() {
        Ability onDestroyAbility = new Ability(effect, selector, condition, null, TriggerType.ON_DESTROY);

        // Tentamos ativar com ON_REVEAL (default do activate sem argumentos)
        onDestroyAbility.activate(game, source, TriggerType.ON_REVEAL);

        verify(effect, never()).activate(any(), any(), any());

        // Verifica se a habilidade é ignorada se o tipo de trigger não coincidir.
    }

    @Test
    void activate_AllTargetsMatch_EffectIsCalledForAll() {
        Target targetA = mock(Target.class);
        Target targetB = mock(Target.class);

        when(selector.selectTargets(game, source)).thenReturn(List.of(targetA, targetB));
        when(condition.matches(game, source, targetA)).thenReturn(true);
        when(condition.matches(game, source, targetB)).thenReturn(true);

        ability.activate(game, source);

        verify(effect, times(1)).activate(game, source, targetA);
        verify(effect, times(1)).activate(game, source, targetB);

        // Verifica se o efeito é ativado para todos os alvos se todos satisfazem a condição.
    }
}