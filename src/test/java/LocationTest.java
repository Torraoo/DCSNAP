import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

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
    void testPlayCardsAddPlayerList(){

    }

}
