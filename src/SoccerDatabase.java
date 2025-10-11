import java.io.*;
import java.util.*;

public class SoccerDatabase {
    private static final String TEAMS_FILE = "data/teams.csv";
    private static final String PLAYERS_FILE = "data/players.csv";

    public static List<Team> loadTeams() {
        List<Team> teams = new ArrayList<>();
        Map<String, Integer> teamPoints = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(TEAMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String teamName = parts[0].trim();
                    String coachName = parts[1].trim();
                    teams.add(new Team(teamName, coachName));
                    teamPoints.put(teamName, 0);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading teams file: " + e.getMessage());
            createTeamsFile();
        }

        return teams;
    }

    public static void saveTeams(List<Team> teams) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TEAMS_FILE))) {
            for (Team team : teams) {
                writer.println(team.getTeamName() + "," + team.getCoachName());
            }
        } catch (IOException e) {
            System.out.println("Error saving teams file: " + e.getMessage());
        }
    }

    public static List<Player> loadPlayers() {
        List<Player> players = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PLAYERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String name = parts[0].trim();
                    int age = Integer.parseInt(parts[1].trim());
                    String position = parts[2].trim();
                    players.add(new Player(name, age, position));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading players file: " + e.getMessage());
            createPlayersFile();
        } catch (NumberFormatException e) {
            System.out.println("Error parsing player age: " + e.getMessage());
        }

        return players;
    }

    public static void savePlayers(List<Player> players) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PLAYERS_FILE))) {
            for (Player player : players) {
                writer.println(player.getName() + "," + player.getDorsal() + "," + player.getPosition());
            }
        } catch (IOException e) {
            System.out.println("Error saving players file: " + e.getMessage());
        }
    }


    public static void addTeam(Team team) {
        List<Team> teams = loadTeams();
        teams.add(team);
        saveTeams(teams);
    }


    public static void addPlayer(Player player) {
        List<Player> players = loadPlayers();
        players.add(player);
        savePlayers(players);
    }


    public static Team findTeamByName(String teamName) {
        List<Team> teams = loadTeams();
        for (Team team : teams) {
            if (team.getTeamName().equalsIgnoreCase(teamName)) {
                return team;
            }
        }
        return null;
    }


    public static Player findPlayerByName(String playerName) {
        List<Player> players = loadPlayers();
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(playerName)) {
                return player;
            }
        }
        return null;
    }

    private static void createTeamsFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TEAMS_FILE))) {
            System.out.println("Created new teams.csv file");
        } catch (IOException e) {
            System.out.println("Error creating teams file: " + e.getMessage());
        }
    }


    private static void createPlayersFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PLAYERS_FILE))) {
            System.out.println("Created new players.csv file");
        } catch (IOException e) {
            System.out.println("Error creating players file: " + e.getMessage());
        }
    }
}

