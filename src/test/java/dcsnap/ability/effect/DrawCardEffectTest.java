package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class DrawCardEffectTest {

    private Game game;
    private Card source;
    private Player targetPlayer;
    private DrawCardEffect effect;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        targetPlayer = mock(Player.class);
        effect = new DrawCardEffect();
    }

    @Test
    void activate_DrawCardOnTargetPlayer(){
        effect.activate(game, source, targetPlayer);

        verify(targetPlayer, times(1)).drawCard();

        // Verifica se o método drawCard é chamado no alvo (Player).
    }

    @Test
    void activate_NonPlayerTarget_DoesNothing(){
        Target nonPlayerTarget = mock(Target.class);

        effect.activate(game, source, nonPlayerTarget);

        // Verifica se nada acontece se o alvo não for um Player.
    }
}