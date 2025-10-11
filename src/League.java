import java.util.List;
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
                System.out.println((i + 1) + ". Name: " + p.getName());
                System.out.println("   Dorsal: " + p.getDorsal());
                System.out.println("   Position: " + p.getPosition());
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
                System.out.println((i + 1) + ". Team Name: " + t.getTeamName());
                System.out.println("   Coach Name: " + t.getCoachName());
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
        System.out.print("Insert player position: ");
        input.nextLine();
        String playerPosition = input.nextLine();

        Player newPlayer = new Player(playerName, playerDorsal, playerPosition);
        SoccerDatabase.addPlayer(newPlayer);
        List<Player> players = SoccerDatabase.loadPlayers();

        System.out.println("\nNew player created and saved:");
        System.out.println("Name: " + newPlayer.getName());
        System.out.println("Dorsal: " + newPlayer.getDorsal());
        System.out.println("Position: " + newPlayer.getPosition());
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
        System.out.println("Team Name: " + newTeam.getTeamName());
        System.out.println("Coach Name: " + newTeam.getCoachName());
        System.out.println("Total teams: " + teams.size());
        safeSleep();
        System.out.println("\nReturning to main menu...");
    }

    static void playerAction(Scanner input) {
        System.out.println("\n=== Player Action ===");
        List<Player> players = SoccerDatabase.loadPlayers();
        if (players.isEmpty()) {
            System.out.println("No players available. Create some players first!");
            return;
        }
        System.out.print("Enter player name for action: ");
        input.nextLine();
        String playerName = input.nextLine();
        Player player = SoccerDatabase.findPlayerByName(playerName);
        if (player == null) {
            System.out.println("Player not found.");
            return;
        }
        System.out.println("Player " + player.getName() + " selected for action.");
    }

    static void teamAction(Scanner input) {
        System.out.println("\n=== Team Action ===");
        List<Team> teams = SoccerDatabase.loadTeams();
        if (teams.isEmpty()) {
            System.out.println("No teams available. Create some teams first!");
            return;
        }
        System.out.print("Enter team name for action: ");
        input.nextLine();
        String teamName = input.nextLine();
        Team team = SoccerDatabase.findTeamByName(teamName);
        if (team == null) {
            System.out.println("Team not found.");
            return;
        }
        System.out.println("Team " + team.getTeamName() + " selected for action.");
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
        players.removeIf(p -> p.getName().equalsIgnoreCase(playerName));
        SoccerDatabase.savePlayers(players);
        System.out.println("Player " + player.getName() + " deleted.");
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
        teams.removeIf(t -> t.getTeamName().equalsIgnoreCase(teamName));
        SoccerDatabase.saveTeams(teams);
        System.out.println("Team " + team.getTeamName() + " deleted.");
    }

}
