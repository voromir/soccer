import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.List;

public class Main {

    static void safeSleep() {
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Sleep interrupted");
        }
    }

    // MENU METHODS
    static void viewPlayers(List<Player> players) {
        System.out.println("\n=== PLAYER INFO ===");
        players = SoccerDatabase.loadPlayers();
        System.out.println("Number of players: " + players.size());
        System.out.println("--------------------------------");

        if (players.isEmpty()) {
            System.out.println("No players found. Create some players first!");
        } else {
            for (int i = 0; i < players.size(); i++) {
                Player p = players.get(i);
                System.out.println((i + 1) + ". Name: " + p.getName());
                System.out.println("   Age: " + p.getAge());
                System.out.println("   Position: " + p.getPosition());
                System.out.println("-----------------------------");
            }
        }
    }

    static void viewTeams(List<Team> teams) {
        System.out.println("\n=== TEAM INFO ===");
        teams = SoccerDatabase.loadTeams();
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

    static void createPlayer(Scanner input, List<Player> players) {
        System.out.println("\n=== Create Player ===");
        System.out.print("Insert player name: ");
        input.nextLine();
        String playerName = input.nextLine();
        System.out.print("Insert player age: ");
        int playerAge = input.nextInt();
        System.out.print("Insert player position: ");
        input.nextLine();
        String playerPosition = input.nextLine();

        Player newPlayer = new Player(playerName, playerAge, playerPosition);
        SoccerDatabase.addPlayer(newPlayer);
        players = SoccerDatabase.loadPlayers();

        System.out.println("\nNew player created and saved:");
        System.out.println("Name: " + newPlayer.getName());
        System.out.println("Age: " + newPlayer.getAge());
        System.out.println("Position: " + newPlayer.getPosition());
        System.out.println("Total players: " + players.size());
        safeSleep();
        System.out.println("\nReturning to main menu...");
    }

    static void createTeam(Scanner input, List<Team> teams) {
        System.out.println("\n=== Create Team ===");
        System.out.print("Insert team name: ");
        input.nextLine();
        String teamName = input.nextLine();
        System.out.print("Insert coach name: ");
        String coachName = input.nextLine();

        Team newTeam = new Team(teamName, coachName);
        SoccerDatabase.addTeam(newTeam);
        teams = SoccerDatabase.loadTeams();

        System.out.println("\nNew team created and saved:");
        System.out.println("Team Name: " + newTeam.getTeamName());
        System.out.println("Coach Name: " + newTeam.getCoachName());
        System.out.println("Total teams: " + teams.size());
        safeSleep();
        System.out.println("\nReturning to main menu...");
    }

    static void playerAction(Scanner input, List<Player> players) {
        System.out.println("\n=== Player Action ===");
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

    static void teamAction(Scanner input, List<Team> teams) {
        System.out.println("\n=== Team Action ===");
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

    static void deletePlayer(Scanner input, List<Player> players) {
        System.out.println("\n=== Delete Player ===");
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
        players.remove(player);
        SoccerDatabase.savePlayers(players);
        System.out.println("Player " + player.getName() + " deleted.");
    }

    static void deleteTeam(Scanner input, List<Team> teams) {
        System.out.println("\n=== Delete Team ===");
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
        teams.remove(team);
        SoccerDatabase.saveTeams(teams);
        System.out.println("Team " + team.getTeamName() + " deleted.");
    }



    public static void main(String[] args) {
        System.out.println("\nWelcome to Soccer");
        System.out.println("--------------------------------");

        List<Player> players = SoccerDatabase.loadPlayers();
        List<Team> teams = SoccerDatabase.loadTeams();

        if (players.isEmpty()) {
            System.out.println("No players found. Create some players using the menu!");
        }
        if (teams.isEmpty()) {
            System.out.println("No teams found. Create some teams using the menu!");
        }
        if (!players.isEmpty() && !teams.isEmpty()) {
            System.out.println("Players and Teams loaded from database.");
        }


        System.out.println("Number of players: " + players.size());
        System.out.println("Number of teams: " + teams.size());
        System.out.println("--------------------------------");

        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n=== Soccer Menu ===");
            System.out.println("1. View All Players");
            System.out.println("2. View Team Info");
            System.out.println("3. Create Player");
            System.out.println("4. Create Team");
            System.out.println("5. Delete Player");
            System.out.println("6. Delete Team");
            System.out.println("7. Player Action");
            System.out.println("8. Team Action");
            System.out.println("9. Exit");

            System.out.print("Select an option: ");
            int option = input.nextInt();
            switch (option) {
                case 1:
                    viewPlayers(players);
                    break;
                case 2:
                    viewTeams(teams);
                    break;
                case 3:
                    createPlayer(input, players);
                    break;
                case 4:
                    createTeam(input, teams);
                    break;
                case 5:
                    deletePlayer(input, players);
                    break;
                case 6:
                    deleteTeam(input, teams);
                    break;
                case 7:
                    playerAction(input, players);
                    break;
                case 8:
                    teamAction(input, teams);
                    break;
                case 9:
                    System.out.println("Exiting the program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }
}