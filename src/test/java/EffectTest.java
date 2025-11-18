import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class ChangePowerEffectTest {

    @Test
    void setPowerEffect() {
        Card card = mock(Card.class);
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.SET, 10);

        effect.activate(card);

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
        ChangePowerEffect effect = new ChangePowerEffect(ChangeType.SET, -10);

        effect.activate(card);

        verify(card).setPower(0);
    }
}