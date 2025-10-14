import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class League {
    static void safeSleep() {
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Sleep interrupted");
        }
    }

    // MENU METHODS
    static void viewPlayers(Scanner input) {
        System.out.println("\n=== PLAYER INFO ===");
        List<Player> players = SoccerDatabase.loadPlayers();
        System.out.println("Number of players: " + players.size());
        System.out.println("--------------------------------");

        if (players.isEmpty()) {
            System.out.println("No players found. Create some players first!");
        } else {
            for (int i = 0; i < players.size(); i++) {
                Player p = players.get(i);
                System.out.println((i + 1) + ". Name: " + p.name());
                System.out.println("   Dorsal: " + p.dorsal());
                System.out.println("   Position: " + p.position());
                System.out.println("-----------------------------");
            }
        }
    }

    static void viewTeams(Scanner input) {
        System.out.println("\n=== TEAM INFO ===");
        List<Team> teams = SoccerDatabase.loadTeams();
        System.out.println("Number of teams: " + teams.size());
        System.out.println("--------------------------------");

        if (teams.isEmpty()) {
            System.out.println("No teams found.");
        } else {
            for (int i = 0; i < teams.size(); i++) {
                Team t = teams.get(i);
                System.out.println((i + 1) + ". Team Name: " + t.teamName());
                System.out.println("   Coach Name: " + t.coachName());
                System.out.println("--------------------------------");
            }
        }
    }

    static void createPlayer(Scanner input) {
        System.out.println("\n=== Create Player ===");
        System.out.print("Insert player name: ");
        input.nextLine();
        String playerName = input.nextLine();
        System.out.print("Insert player dorsal: ");
        int playerDorsal = input.nextInt();
        if (playerDorsal < 0 || playerDorsal > 100) {
            System.out.println("Error: Dorsal must be between 0 and 100.");
            safeSleep();
            System.out.println("\nReturning to main menu...");
            return;
        }
        System.out.print("Insert player position: ");
        input.nextLine();
        String playerPosition = input.nextLine();

        Player newPlayer = new Player(playerName, playerDorsal, playerPosition);
        SoccerDatabase.addPlayer(newPlayer);
        List<Player> players = SoccerDatabase.loadPlayers();

        System.out.println("\nNew player created and saved:");
        System.out.println("Name: " + newPlayer.name());
        System.out.println("Dorsal: " + newPlayer.dorsal());
        System.out.println("Position: " + newPlayer.position());
        System.out.println("Total players: " + players.size());
        safeSleep();
        System.out.println("\nReturning to main menu...");
    }

    static void createTeam(Scanner input) {
        System.out.println("\n=== Create Team ===");
        System.out.print("Insert team name: ");
        input.nextLine();
        String teamName = input.nextLine();
        System.out.print("Insert coach name: ");
        String coachName = input.nextLine();

        Team newTeam = new Team(teamName, coachName);
        SoccerDatabase.addTeam(newTeam);
        List<Team> teams = SoccerDatabase.loadTeams();

        System.out.println("\nNew team created and saved:");
        System.out.println("Team Name: " + newTeam.teamName());
        System.out.println("Coach Name: " + newTeam.coachName());
        System.out.println("Total teams: " + teams.size());
        safeSleep();
        System.out.println("\nReturning to main menu...");
    }

   static void playMatch(Scanner input) {
        System.out.println("\n=== Play a Match ===");
        List<Team> teams = SoccerDatabase.loadTeams();
        if (teams.size() < 2) {
            System.out.println("Not enough teams to play a match. Please create more teams.");
            return;
        }
        System.out.print("Enter home team name: ");
        input.nextLine();
        String homeTeamName = input.nextLine();
        Team homeTeam = SoccerDatabase.findTeamByName(homeTeamName);
        if (homeTeam == null) {
            System.out.println("Home team not found.");
            return;
        }
        System.out.print("Enter away team name: ");
        String awayTeamName = input.nextLine();
        Team awayTeam = SoccerDatabase.findTeamByName(awayTeamName);
        if (awayTeam == null) {
            System.out.println("Away team not found.");
            return;
        }
        if (homeTeam.teamName().equalsIgnoreCase(awayTeam.teamName())) {
            System.out.println("A team cannot play against itself. Please choose different teams.");
            return;
        }

        int homeGoals = (int) (Math.random() * 5);
        int awayGoals = (int) (Math.random() * 5);

        SoccerDatabase.addMatchResult(homeTeam.teamName(), awayTeam.teamName(), homeGoals, awayGoals, "2024-01-01");

        System.out.println("\nMatch Result:");
        System.out.println(homeTeam.teamName() + " " + homeGoals + " - " + awayGoals + " " + awayTeam.teamName());
    }

    static void leagueResults(Scanner input) {
        System.out.println("\n=== League Results ===");
        List<Match> matches = SoccerDatabase.loadMatches();
        if (matches.isEmpty()) {
            System.out.println("No matches played yet.");
            return;
        }

        // Show recent matches
        System.out.println("\nRecent Matches:");
        System.out.printf("%-18s %2s - %-2s %-18s %-12s\n", "Home Team", "H", "A", "Away Team", "Date");
        System.out.println("---------------------------------------------------------------");
        for (Match match : matches) {
            System.out.printf("%-18s %2d - %-2d %-18s %-12s\n",
                match.homeTeam(), match.homeScore(), match.awayScore(), match.awayTeam(), match.date());
        }

        // Show league standings
        System.out.println("\n=== League Standings ===");
        List<Map.Entry<String, Integer>> standings = SoccerDatabase.getLeagueStandings();

        if (!standings.isEmpty()) {
            System.out.printf("%-4s %-20s %-6s\n", "Pos", "Team", "Points");
            System.out.println("--------------------------------");
            for (int i = 0; i < standings.size(); i++) {
                Map.Entry<String, Integer> entry = standings.get(i);
                String trophy = (i == 0) ? " 🏆" : "";
                System.out.printf("%-4d %-20s %-6d%s\n",
                    i + 1, entry.getKey(), entry.getValue(), trophy);
            }

            System.out.println("--------------------------------");
            System.out.println("Total matches played: " + matches.size());

            // Show the champion (team with highest points)
            Map.Entry<String, Integer> champion = standings.get(0);
            System.out.println("The league champion is 🏆 " + champion.getKey() + " 🏆 with " + champion.getValue() + " points!");
        }
    }

    static void deletePlayer(Scanner input) {
        System.out.println("\n=== Delete Player ===");
        List<Player> players = SoccerDatabase.loadPlayers();
        if (players.isEmpty()) {
            System.out.println("No players available to delete.");
            return;
        }
        System.out.print("Enter player name to delete: ");
        input.nextLine();
        String playerName = input.nextLine();
        Player player = SoccerDatabase.findPlayerByName(playerName);
        if (player == null) {
            System.out.println("Player not found.");
            return;
        }
        players.removeIf(p -> p.name().equalsIgnoreCase(playerName));
        SoccerDatabase.savePlayers(players);
        System.out.println("Player " + player.name() + " deleted.");
    }

    static void deleteTeam(Scanner input) {
        System.out.println("\n=== Delete Team ===");
        List<Team> teams = SoccerDatabase.loadTeams();
        if (teams.isEmpty()) {
            System.out.println("No teams available to delete.");
            return;
        }
        System.out.print("Enter team name to delete: ");
        input.nextLine();
        String teamName = input.nextLine();
        Team team = SoccerDatabase.findTeamByName(teamName);
        if (team == null) {
            System.out.println("Team not found.");
            return;
        }
        teams.removeIf(t -> t.teamName().equalsIgnoreCase(teamName));
        SoccerDatabase.saveTeams(teams);
        System.out.println("Team " + team.teamName() + " deleted.");
    }
}
