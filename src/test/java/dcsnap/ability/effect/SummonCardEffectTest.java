package dcsnap.ability.effect;

import dcsnap.ability.Ability;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Location;
import dcsnap.model.Target;
import dcsnap.model.Player;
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
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        targetLocation = mock(Location.class);
        owner = mock(Player.class);

        // fresh card per test (avoid state leaks like setRevealed(true))
        summonedCard = new Card("Token", "No Ability", 1, 0, Ability.NO_ABILITY);
        effect = new SummonCardEffect(summonedCard);

        when(game.getOwnerof(source)).thenReturn(owner);
    }

    @Test
    void activate_SummonCardToLocation() {
        effect.activate(game, source, targetLocation);

        verify(targetLocation).playCard(owner, summonedCard);
    }

    @Test
    void activate_TargetIsNotLocation_DoesNothing() {
        Target nonLocationTarget = mock(Target.class);

        effect.activate(game, source, nonLocationTarget);

        verifyNoInteractions(targetLocation);
    }


}
