import dcsnap.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CardTest {

    @Test
    void cardStoresConstructorValues() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", 5, 3, ability);

        assertEquals("Batman", card.getName());
        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());
    }

    @Test
    void cardInitialPowerAndCostMatchBaseValues() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", 5, 3, ability);

        assertEquals(5, card.getPower());
        assertEquals(3, card.getCost());
    }

    @Test
    void cardCostCanBeUpdatedIndependentlyFromBaseCost() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", 5, 3, ability);

        card.setCost(2);

        assertEquals(2, card.getCost());        // updated value
        assertEquals(3, card.getBaseCost());    // base value unchanged
    }

    @Test
    void cardPowerCanBeUpdatedIndependentlyFromBasePower() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", 5, 3, ability);

        card.setPower(2);

        assertEquals(2, card.getPower());        // updated value
        assertEquals(5, card.getBasePower());    // base value unchanged
    }
    @Test
    void CardActivateTest(){
        Ability ability = Mockito.mock(Ability.class);
        Game game = Mockito.mock(Game.class);
        Card card = new Card("Batman", 5, 3, ability);
        card.activate(game);

        verify(ability).activate(game,card);


    }
    @Test
    void CardActivateAbilityEffect(){
        Game game = Mockito.mock(Game.class);
        Effect effect = new ChangePowerEffect(ChangeType.ADD,3);
        Ability ability = new ApplyToItselfAbility(effect,"adicionar 3+ e poder");
        Card card = new Card("Superman",10,2,ability);
        card.activate(game);
        assertEquals(13,card.getPower());


    }
}
