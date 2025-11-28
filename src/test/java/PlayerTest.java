import dcsnap.model.Player;
import org.junit.jupiter.api.BeforeEach;

public class PlayerTest {

    private Player player;
    private static final int Max_Hand = 7;

    @BeforeEach
    void setUp(){
        player  = new Player("Tony Stark");
    }

    
}
