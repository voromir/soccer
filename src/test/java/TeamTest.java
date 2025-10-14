import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    @Test
    void testTeamCreation() {
        Team team = new Team("FC Barcelona", "Xavi Hernandez");

        assertEquals("FC Barcelona", team.teamName());
        assertEquals("Xavi Hernandez", team.coachName());
    }

    @Test
    void testTeamEquality() {
        Team team1 = new Team("Real Madrid", "Carlo Ancelotti");
        Team team2 = new Team("Real Madrid", "Carlo Ancelotti");
        Team team3 = new Team("Manchester United", "Erik ten Hag");

        assertEquals(team1, team2);
        assertNotEquals(team1, team3);
    }

    @Test
    void testTeamToString() {
        Team team = new Team("Liverpool FC", "Jurgen Klopp");
        String expected = "Team[teamName=Liverpool FC, coachName=Jurgen Klopp]";

        assertEquals(expected, team.toString());
    }

    @Test
    void testTeamWithEmptyValues() {
        Team team = new Team("", "");

        assertEquals("", team.teamName());
        assertEquals("", team.coachName());
    }
}
