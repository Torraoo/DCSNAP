package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.RandomEligibleLocationTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RandomEligibleLocationTargetSelectorTest {

    private Game game;
    private Card source;
    private Player owner;
    private Board board;
    private Location loc1;
    private Location loc2;
    private Location loc3;
    private RandomEligibleLocationTargetSelector selector;
    private Random mockRng;

    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        game = mock(Game.class);
        source = mock(Card.class);
        owner = mock(Player.class);
        board = mock(Board.class);
        loc1 = mock(Location.class);
        loc2 = mock(Location.class);
        loc3 = mock(Location.class);
        selector = new RandomEligibleLocationTargetSelector();

        when(game.getOwnerof(source)).thenReturn(owner);
        when(game.getBoard()).thenReturn(board);
        when(board.getLocations()).thenReturn(List.of(loc1, loc2, loc3));

        // Define que a source não está em nenhuma destas localizações por padrão, a não ser que o teste especifique isso.
        when(board.getLocationOf(source)).thenReturn(null);

        mockRng = mock(Random.class);
        Field rngField = RandomEligibleLocationTargetSelector.class.getDeclaredField("rng");
        rngField.setAccessible(true);
        rngField.set(selector, mockRng);

        when(loc1.hasSpace(owner)).thenReturn(true);
        when(loc2.hasSpace(owner)).thenReturn(true);
        when(loc3.hasSpace(owner)).thenReturn(false);
    }

    @Test
    void selectTargets_SelectsOneRandomEligibleLocation() {
        when(mockRng.nextInt(anyInt())).thenReturn(0);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(loc1, targets.get(0));
        assertTrue(targets.get(0) instanceof Location);

        // Verifica se um local elegível é selecionado (o primeiro da lista).
    }

    @Test
    void selectTargets_ExcludesCurrentLocation() {
        // A carta está no loc1, então loc1 não deve ser elegível mesmo tendo espaço.
        when(board.getLocationOf(source)).thenReturn(loc1);
        when(mockRng.nextInt(anyInt())).thenReturn(0);

        // Como loc3 está cheio e loc1 é a atual, só loc2 sobra.
        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(loc2, targets.get(0));

        // Verifica se a localização atual da carta é excluída da seleção.
    }

    @Test
    void selectTargets_NoEligibleLocations_ReturnsEmptyList(){
        when(loc1.hasSpace(owner)).thenReturn(false);
        when(loc2.hasSpace(owner)).thenReturn(false);
        when(loc3.hasSpace(owner)).thenReturn(false);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());

        // Verifica se retorna uma lista vazia se não houver locais elegíveis.
    }

    @Test
    void selectTargets_NoOwner_ReturnsEmptyList(){
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());

        // Verifica se retorna uma lista vazia se a carta não tiver dono.
    }
}
