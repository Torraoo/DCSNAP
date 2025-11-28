    import dcsnap.ability.effect.ChangeCostEffect;
    import dcsnap.ability.effect.ChangePowerEffect;
    import dcsnap.ability.ChangeType;
    import dcsnap.ability.effect.Effect;
    import dcsnap.model.Card;
    import dcsnap.model.Game;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;
    import static org.mockito.Mockito.*;

    class ChangePowerEffectTest {


        private Game game;
        private Card card;
        private Card target;

        @BeforeEach
        void setUp (){
            game = mock(Game.class);
            card = mock (Card.class);
            target = mock(Card.class);
        }
        @Test
        void setPowerEffect() {

            ChangePowerEffect effect = new ChangePowerEffect(ChangeType.SET, 10);

            effect.activate(game,card,target);

            verify(target).setPower(10);
        }

        @Test
        void addPowerEffect() {

            when(target.getPower()).thenReturn(5);

            ChangePowerEffect effect = new ChangePowerEffect(ChangeType.ADD, 3);

            effect.activate(game,card,target);

            verify(target).setPower(8);
        }

        @Test
        void multiplyPowerEffect() {

            when(target.getPower()).thenReturn(5);

            ChangePowerEffect effect = new ChangePowerEffect(ChangeType.MULTIPLY, 4);

            effect.activate(game,card,target);

            verify(target).setPower(20);
        }
    }
    class ChangeCostEffectTest{

        private Game game;
        private Card card;
        private Card target;

        @BeforeEach
        void setUp () {
            game = mock(Game.class);
            card = mock(Card.class);
            target = mock(Card.class);
        }
        @Test
        void setCostEffect() {
            Effect effect = new ChangeCostEffect(ChangeType.SET, -10);

            effect.activate(game,card,target);

            verify(target).setCost(0);
        }
    }