package dcsnap.ability.effect;

import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class BounceEffectTest {

    private Game game;
    private Board board;
    private Player owner;

    private Card source;
    private Card target;

    private BounceEffect effect;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        board = mock(Board.class);
        owner = mock(Player.class);

        source = mock(Card.class);
        target = mock(Card.class);

        effect = new BounceEffect();

        // IMPORTANT: BounceEffect uses game.getBoard().removeCard(...)
        when(game.getBoard()).thenReturn(board);
        when(game.getOwnerof(target)).thenReturn(owner);
    }



    @Test
    void activateBounceWithFullHand() {
        when(owner.addToHand(target)).thenReturn(false);

        effect.activate(game, source, target);

        verify(owner).addToHand(target);
        verify(board, never()).removeCard(any());
    }

    @Test
    void activateBounce_NoOwner_DoesNothing() {
        when(game.getOwnerof(target)).thenReturn(null);

        effect.activate(game, source, target);

        verify(board, never()).removeCard(any());
    }
}
