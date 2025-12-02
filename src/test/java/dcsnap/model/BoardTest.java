package dcsnap.model;


import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

    class BoardTest {

        private Location left;
        private Location middle;
        private Location right;
        private Board board;
        private Player player;
        private Card c1;
        private Card c2;
        private Card c3;
        private Card c4;
        private Card c5;
        private Card c6;

        @BeforeEach
        void setUp() {
            left = mock(Location.class);
            middle = mock(Location.class);
            right = mock(Location.class);

            board = new Board(left, middle, right);

            player = mock(Player.class);
            c1 = mock(Card.class);
            c2 = mock(Card.class);
            c3 = mock(Card.class);
            c4 = mock(Card.class);
            c5 = mock(Card.class);
            c6 = mock(Card.class);
        }

        @Test
        void testGetters() {
            assertSame(left, board.getLeft());
            assertSame(middle, board.getMiddle());
            assertSame(right, board.getRight());
        }

        @Test
        void testGetLocations() {
            List<Location> locations = board.getLocations();

            assertEquals(3, locations.size());
            assertSame(left, locations.get(0));
            assertSame(middle, locations.get(1));
            assertSame(right, locations.get(2));
        }

        @Test
        void testGetLocationByIndex() {
            assertSame(left, board.getLocation(0));
            assertSame(middle, board.getLocation(1));
            assertSame(right, board.getLocation(2));
        }

        @Test
        void testGetLocationInvalidIndexThrows() {
            assertThrows(IllegalArgumentException.class, () -> board.getLocation(-1));
            assertThrows(IllegalArgumentException.class, () -> board.getLocation(3));
        }

        @Test
        void testGetCardsAggregatesFromAllLocationsForPlayer() {
            when(left.getCards(player)).thenReturn(List.of(c1, c2));
            when(middle.getCards(player)).thenReturn(List.of(c3));
            when(right.getCards(player)).thenReturn(List.of(c4, c5, c6));

            List<Card> cards = board.getCards(player);

            assertEquals(6, cards.size());
            assertTrue(cards.containsAll(List.of(c1, c2, c3, c4, c5, c6)));
        }

        @Test
        void testGetAllCardsAggregatesFromAllLocations() {
            when(left.getAllCards()).thenReturn(List.of(c1, c2));
            when(middle.getAllCards()).thenReturn(List.of(c3));
            when(right.getAllCards()).thenReturn(List.of(c4, c5));

            List<Card> all = board.getAllCards();

            assertEquals(5, all.size());
            assertTrue(all.containsAll(List.of(c1, c2, c3, c4, c5)));
        }

        @Test
        void testRemoveCardDelegatesToAllLocations() {
            Card target = mock(Card.class);

            board.removeCard(target);


            verify(left).removeCard(target);
            verify(middle).removeCard(target);
            verify(right).removeCard(target);
        }
    }

