import dcsnap.ChangeCostEffect;
import dcsnap.ChangePowerEffect;
import dcsnap.ChangeType;
import dcsnap.Effect;
import dcsnap.Card;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class ChangePowerEffectTest {

    @Test
    void setPowerEffect() {
        Card card = mock(Card.class);
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.SET, 10);

        effect.activate();

        verify(card).setPower(10);
    }

    @Test
    void addPowerEffect() {
        Card card = mock(Card.class);
        when(card.getPower()).thenReturn(5);

        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.ADD, 3);

        effect.activate(card);

        verify(card).setPower(8);
    }

    @Test
    void multiplyPowerEffect() {
        Card card = mock(Card.class);
        when(card.getPower()).thenReturn(5);

        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.MULTIPLY, 4);

        effect.activate(card);

        verify(card).setPower(20);
    }
}
class ChangeCostEffectTest{
    @Test
    void setCostEffect() {
        Card card = mock(Card.class);
        Effect effect = new ChangeCostEffect(ChangeType.SET, -10);

        effect.activate(card);

        verify(card).setCost(0);
    }
}