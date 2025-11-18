import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LocationTest {

    @Test
    void testPlayCard(){
        Player p1 = mock(Player.class);
        Player p2 = mock(Player.class);
        Game game = mock(Game.class);

        Location location = new Location("Test", p1, p2);

        Card card = mock(Card.class);

        location.playCard(p1, card, game);
        assertTrue(location.getCards(p1).contains(card));


    }
    @Test
    void testPlayCardNotAddedWhenMaxReached() {
        Player p1 = mock(Player.class);
        Player p2 = mock(Player.class);
        Game game = mock(Game.class);
        Location location = new Location("Test", p1, p2);


        for (int i = 0; i < Location.MAX_CARDS; i++) {
            location.playCard(p1, mock(Card.class), game);
        }

        int sizeBefore = location.getCards(p1).size();

        Card extraCard = mock(Card.class);
        location.playCard(p1, extraCard, game);

        assertEquals(sizeBefore, location.getCards(p1).size());

        assertFalse(location.getCards(p1).contains(extraCard));
    }
    @Test
    void testPlayCardsAddPlayerList(){

    }

}
