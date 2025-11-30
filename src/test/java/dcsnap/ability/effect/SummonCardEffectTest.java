package dcsnap.ability.effect;

import dcsnap.ability.Ability;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class SummonCardEffectTest {

    private Game game;
    private Card source;
    private Location targetLocation;
    private Player owner;
    private Card summonedCard;
    private SummonCardEffect effect;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        targetLocation = mock(Location.class);
        owner = mock(Player.class);
        summonedCard = new Card("Token", "No Ability", 1, 0, Ability.NO_ABILITY);
        effect = new SummonCardEffect(summonedCard);

        when(game.getOwnerof(source)).thenReturn(owner);
    }

    @Test
    void activate_SummonCardToLocation(){
        effect.activate(game, source, targetLocation);

        verify(targetLocation).playCard(owner, summonedCard);

        // Verifica se a carta é jogada pelo owner na localização pretendida.
    }

    @Test
    void activate_TargetIsNotLocation_DoesNothing(){
        Target nonLocationTarget = mock(Target.class);

        effect.activate(game, source, nonLocationTarget);

        verify(targetLocation, never()).playCard(any(), any());

        // Verifica se nada acontece se o alvo não for uma Location.
    }


    @Test
    void activate_NoOwner_StillTriesToPlayCard(){
        when(game.getOwnerof(source)).thenReturn(null);

        effect.activate(game, source, targetLocation);

        verify(targetLocation).playCard(null, summonedCard);

        // Verifica se a carta é jogada mesmo se não tiver dono.
    }
}