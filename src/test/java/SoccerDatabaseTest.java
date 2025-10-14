import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.*;
import java.nio.file.Path;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SoccerDatabaseTest {

    @TempDir
    Path tempDir;

    private String originalTeamsFile;
    private String originalPlayersFile;
    private String originalLeagueFile;

    @BeforeEach
    void setUp() throws Exception {
        // Create temporary test files
        File teamsFile = tempDir.resolve("teams.csv").toFile();
        File playersFile = tempDir.resolve("players.csv").toFile();
        File leagueFile = tempDir.resolve("league.csv").toFile();

        // Create test data
        try (PrintWriter writer = new PrintWriter(new FileWriter(teamsFile))) {
            writer.println("FC Barcelona,Xavi Hernandez");
            writer.println("Real Madrid,Carlo Ancelotti");
            writer.println("Liverpool FC,Jurgen Klopp");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(playersFile))) {
            writer.println("Lionel Messi,10,Forward");
            writer.println("Sergio Ramos,4,Defender");
            writer.println("Mohamed Salah,11,Forward");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(leagueFile))) {
            writer.println("FC Barcelona,Real Madrid,2,1,2024-10-14");
            writer.println("Liverpool FC,FC Barcelona,1,1,2024-10-15");
            writer.println("Real Madrid,Liverpool FC,3,0,2024-10-16");
        }

        // Use reflection to set the file paths for testing
        setPrivateStaticField("TEAMS_FILE", teamsFile.getAbsolutePath());
        setPrivateStaticField("PLAYERS_FILE", playersFile.getAbsolutePath());
        setPrivateStaticField("LEAGUE_FILE", leagueFile.getAbsolutePath());
    }

    @SuppressWarnings("unchecked")
    private void setPrivateStaticField(String fieldName, String value) throws Exception {
        var field = SoccerDatabase.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        // Remove final modifier
        var modifiersField = field.getClass().getDeclaredField("modifiers");
        modifiersField.setAccessible(true);
        modifiersField.setInt(field, field.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
        field.set(null, value);
    }

    @Test
    void testLoadTeams() {
        List<Team> teams = SoccerDatabase.loadTeams();

        assertEquals(3, teams.size());
        assertEquals("FC Barcelona", teams.get(0).teamName());
        assertEquals("Xavi Hernandez", teams.get(0).coachName());
        assertEquals("Real Madrid", teams.get(1).teamName());
        assertEquals("Liverpool FC", teams.get(2).teamName());
    }

    @Test
    void testLoadPlayers() {
        List<Player> players = SoccerDatabase.loadPlayers();

        assertEquals(3, players.size());
        assertEquals("Lionel Messi", players.get(0).name());
        assertEquals(10, players.get(0).dorsal());
        assertEquals("Forward", players.get(0).position());
    }

    @Test
    void testLoadMatches() {
        List<Match> matches = SoccerDatabase.loadMatches();

        assertEquals(3, matches.size());
        assertEquals("FC Barcelona", matches.get(0).homeTeam());
        assertEquals("Real Madrid", matches.get(0).awayTeam());
        assertEquals(2, matches.get(0).homeScore());
        assertEquals(1, matches.get(0).awayScore());
    }

    @Test
    void testFindTeamByName() {
        Team team = SoccerDatabase.findTeamByName("FC Barcelona");

        assertNotNull(team);
        assertEquals("FC Barcelona", team.teamName());
        assertEquals("Xavi Hernandez", team.coachName());
    }

    @Test
    void testFindTeamByNameNotFound() {
        Team team = SoccerDatabase.findTeamByName("Chelsea FC");

        assertNull(team);
    }

    @Test
    void testFindPlayerByName() {
        Player player = SoccerDatabase.findPlayerByName("Lionel Messi");

        assertNotNull(player);
        assertEquals("Lionel Messi", player.name());
        assertEquals(10, player.dorsal());
        assertEquals("Forward", player.position());
    }

    @Test
    void testFindPlayerByNameNotFound() {
        Player player = SoccerDatabase.findPlayerByName("Cristiano Ronaldo");

        assertNull(player);
    }

    @Test
    void testCalculateTeamPoints() {
        Map<String, Integer> teamPoints = SoccerDatabase.calculateTeamPoints();

        // FC Barcelona: Win (3) + Draw (1) = 4 points
        // Real Madrid: Loss (0) + Win (3) = 3 points
        // Liverpool FC: Draw (1) + Loss (0) = 1 point
        assertEquals(4, teamPoints.get("FC Barcelona"));
        assertEquals(3, teamPoints.get("Real Madrid"));
        assertEquals(1, teamPoints.get("Liverpool FC"));
    }

    @Test
    void testGetLeagueStandings() {
        List<Map.Entry<String, Integer>> standings = SoccerDatabase.getLeagueStandings();

        assertEquals(3, standings.size());
        // Should be sorted by points descending
        assertEquals("FC Barcelona", standings.get(0).getKey());
        assertEquals(4, standings.get(0).getValue());
        assertEquals("Real Madrid", standings.get(1).getKey());
        assertEquals(3, standings.get(1).getValue());
        assertEquals("Liverpool FC", standings.get(2).getKey());
        assertEquals(1, standings.get(2).getValue());
    }
}
