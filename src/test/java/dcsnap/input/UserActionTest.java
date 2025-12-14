package dcsnap.input;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserActionTest {

    @Test
    void createPlayCardAction(){
        int handIndex = 1;
        int locationIndex = 2;
        UserAction action = UserAction.playCard(handIndex, locationIndex);

        assertEquals(UserActionType.PLAY_CARD, action.getType());
        assertEquals(handIndex, action.getHandIndex());
        assertEquals(locationIndex, action.getLocationIndex());
        assertNull(action.getNavigationType());

        // Verifica a criação e os valores de um UserAction para jogar carta.
    }

    @Test
    void createEndTurnAction(){
        UserAction action = UserAction.endTurn();

        assertEquals(UserActionType.END_TURN, action.getType());
        assertEquals(-1, action.getHandIndex());
        assertEquals(-1, action.getLocationIndex());
        assertNull(action.getNavigationType());

        // Verifica a criação e os valores de um UserAction para terminar o turno.
    }

    @Test
    void createSurrenderAction(){
        UserAction action = UserAction.surrender();

        assertEquals(UserActionType.SURRENDER, action.getType());
        assertEquals(-1, action.getHandIndex());

        // Verifica a criação e os valores de um UserAction para render-se.
    }

    @Test
    void createNavigateLocationAction(){
        int delta = 1;
        UserAction action = UserAction.navigateLocation(delta);

        assertEquals(UserActionType.NAVIGATION, action.getType());
        assertEquals(NavigationType.LOCATION, action.getNavigationType());
        assertEquals(delta, action.getDelta());

        // Verifica a criação e os valores de um UserAction para navegação de localização.
    }

    @Test
    void createNavigateHandAction(){
        int delta = -1;
        UserAction action = UserAction.navigateHand(delta);

        assertEquals(UserActionType.NAVIGATION, action.getType());
        assertEquals(NavigationType.HAND, action.getNavigationType());
        assertEquals(delta, action.getDelta());

        // Verifica a criação e os valores de um UserAction para navegação de mão.
    }

    @Test
    void createUndoAction(){
        UserAction action = UserAction.undo();

        assertEquals(UserActionType.UNDO, action.getType());
        assertEquals(-1, action.getHandIndex());
        assertEquals(0, action.getDelta());
        assertNull(action.getNavigationType());

        // Verifica a criação e os valores de um UserAction para desfazer (undo).
    }
}