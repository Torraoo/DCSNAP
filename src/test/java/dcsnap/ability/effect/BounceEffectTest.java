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
    private Card source;
    private Card target;
    private Player owner;
    private Board board;
    private BounceEffect effect;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
        owner = mock(Player.class);
        board = mock(Board.class);
        effect = new BounceEffect();

        when(game.getBoard()).thenReturn(board);
        when(game.getOwnerof(target)).thenReturn(owner);
    }

    @Test
    void activateBounce(){
        when(owner.addToHand(target)).thenReturn(true);

        effect.activate(game, source, target);
        verify(owner).addToHand(target);
        verify(board).removeCard(target);
    }

    @Test
    void ActivateBounceWithFullHand(){
        when(owner.addToHand(target)).thenReturn(false);

        effect.activate(game, source, target);
        verify(owner).addToHand(target);
        verify(board, never()).removeCard(target);
    }
}
