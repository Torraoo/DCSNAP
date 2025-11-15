import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CardTest {
    @Test
    void cardInitializesValuesCorrectly() {
        Ability ability = Mockito.mock(Ability.class);

        Card card = new Card("Batman",5, 3,ability,"description");
        assertEquals("Batman",card.getName());
        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(5, card.getPower());
        assertEquals(3, card.getCost());
        assertEquals("description",card.getDescription());

    }
}
