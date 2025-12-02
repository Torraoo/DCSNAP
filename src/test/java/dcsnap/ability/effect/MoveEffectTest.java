package dcsnap.ability.effect;

import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;


public class MoveEffectTest {
    private Game game;
    private Card source;
    private Location destination;
    private Player owner;
    private Board board;
    private Location currentlocation;
    private MoveEffect effect;


    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        destination = mock(Location.class);
        owner = mock(Player.class);
        board = mock(Board.class);
        currentlocation = mock(Location.class);
        effect = new MoveEffect();

        when(game.getOwnerof(source)).thenReturn(owner);
        when(game.getBoard()).thenReturn(board);
        when(destination.hasSpace(owner)).thenReturn(true);
        when(board.getLocationOf(source)).thenReturn(currentlocation);
    }

    @Test
    void activateMoveSuccessful(){
        effect.activate(game, source, destination);
        verify(currentlocation).removeCard(source);
        verify(destination).playCard(owner, source);
        //Deve remover a carta da loc atual e adicionar à destino
    }

    @Test
    void activateMoveInBoardHasNoSpace(){
        when(destination.hasSpace(owner)).thenReturn(false);

        effect.activate(game, source, destination);

        verify(currentlocation, never()).removeCard(source);
        verify(destination, never()).playCard(owner, source);
        //Se não houver espaço na localização devida, então a carta n deve puder ser movida
    }

    @Test
    void activateMoveNoOwner(){
        when(game.getOwnerof(source)).thenReturn(null);

        effect.activate(game, source, destination);

        verify(board, never()).getLocationOf(any());
        verify(currentlocation, never()).removeCard(any());
        verify(destination, never()).playCard(any(), any());
    }


}
