import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatchTest {

    @Test
    void testMatchCreation() {
        Match match = new Match("FC Barcelona", "Real Madrid", 2, 1, "2024-10-14");

        assertEquals("FC Barcelona", match.homeTeam());
        assertEquals("Real Madrid", match.awayTeam());
        assertEquals(2, match.homeScore());
        assertEquals(1, match.awayScore());
        assertEquals("2024-10-14", match.date());
    }

    @Test
    void testMatchEquality() {
        Match match1 = new Match("Liverpool", "Manchester City", 3, 1, "2024-10-14");
        Match match2 = new Match("Liverpool", "Manchester City", 3, 1, "2024-10-14");
        Match match3 = new Match("Chelsea", "Arsenal", 0, 2, "2024-10-14");

        assertEquals(match1, match2);
        assertNotEquals(match1, match3);
    }

    @Test
    void testDrawMatch() {
        Match drawMatch = new Match("Juventus", "AC Milan", 2, 2, "2024-10-14");

        assertEquals(drawMatch.homeScore(), drawMatch.awayScore());
    }

    @Test
    void testHighScoringMatch() {
        Match highScoreMatch = new Match("Team A", "Team B", 5, 4, "2024-10-14");

        assertEquals(5, highScoreMatch.homeScore());
        assertEquals(4, highScoreMatch.awayScore());
        assertTrue(highScoreMatch.homeScore() + highScoreMatch.awayScore() > 8);
    }

    @Test
    void testZeroScoreMatch() {
        Match zeroMatch = new Match("Team X", "Team Y", 0, 0, "2024-10-14");

        assertEquals(0, zeroMatch.homeScore());
        assertEquals(0, zeroMatch.awayScore());
    }
}
