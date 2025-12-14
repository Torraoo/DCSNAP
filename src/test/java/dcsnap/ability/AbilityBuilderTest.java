package dcsnap.ability;

import dcsnap.ability.effect.Effect;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class AbilityBuilderTest {

    @Test
    void build_WithDefaults() {
        Ability ability = AbilityBuilder.with(mock(Effect.class)).build();

        assertEquals(TriggerType.ON_REVEAL, ability.getTriggerType());

        // Verifica se o builder usa ON_REVEAL como trigger padrão se não for especificado.
    }

    @Test
    void build_WithSpecificValues() {
        Effect effect = mock(Effect.class);
        Ability ability = AbilityBuilder.with(effect)
                .trigger(TriggerType.ON_DESTROY)
                .build();

        assertEquals(TriggerType.ON_DESTROY, ability.getTriggerType());
        assertEquals(effect, ability.getEffect());

        // Verifica se o builder define corretamente o trigger e o efeito quando especificados.
    }
}