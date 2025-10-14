import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void testPlayerCreation() {
        Player player = new Player("Lionel Messi", 10, "Forward");

        assertEquals("Lionel Messi", player.name());
        assertEquals(10, player.dorsal());
        assertEquals("Forward", player.position());
    }

    @Test
    void testPlayerEquality() {
        Player player1 = new Player("Cristiano Ronaldo", 7, "Forward");
        Player player2 = new Player("Cristiano Ronaldo", 7, "Forward");
        Player player3 = new Player("Neymar", 10, "Forward");

        assertEquals(player1, player2);
        assertNotEquals(player1, player3);
    }

    @Test
    void testPlayerToString() {
        Player player = new Player("Kylian Mbappe", 7, "Forward");
        String expected = "Player[name=Kylian Mbappe, dorsal=7, position=Forward]";

        assertEquals(expected, player.toString());
    }

    @Test
    void testValidDorsalNumbers() {
        // Test boundary values for dorsal validation
        Player player1 = new Player("Test Player", 0, "Goalkeeper");
        Player player2 = new Player("Test Player", 100, "Midfielder");

        assertEquals(0, player1.dorsal());
        assertEquals(100, player2.dorsal());
    }
}
