import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CardTest {
    @Test
    void cardInitializesValuesCorrectly() {
        Card card = new Card(5, 3);

        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(5, card.getPower());
        assertEquals(3, card.getCost());
    }
}
