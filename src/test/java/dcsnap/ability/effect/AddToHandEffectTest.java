package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Player;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class AddToHandEffectTest {

    @Test
    void activate_AddsCardToTargetPlayersHand() {
        Player p = mock(Player.class);
        Card toAdd = mock(Card.class);

        AddToHandEffect effect = new AddToHandEffect(toAdd);
        effect.activate(null, null, p);

        verify(p, times(1)).addToHand(toAdd);
        verifyNoMoreInteractions(p);
    }

    @Test
    void activate_DoesNothing_WhenTargetIsNotPlayer() {
        Card toAdd = mock(Card.class);
        AddToHandEffect effect = new AddToHandEffect(toAdd);

        effect.activate(null, null, mock(Card.class));

        // no exception = pass
    }
}
