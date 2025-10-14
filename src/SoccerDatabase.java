import java.io.*;
import java.util.*;

public class SoccerDatabase {
    private static final String TEAMS_FILE = "data/teams.csv";
    private static final String PLAYERS_FILE = "data/players.csv";
    private static final String LEAGUE_FILE = "data/league.csv";

    public static List<Team> loadTeams() {
        List<Team> teams = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(TEAMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String teamName = parts[0].trim();
                    String coachName = parts[1].trim();
                    teams.add(new Team(teamName, coachName));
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
                writer.println(team.teamName() + "," + team.coachName());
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
                writer.println(player.name() + "," + player.dorsal() + "," + player.position());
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
            if (team.teamName().equalsIgnoreCase(teamName)) {
                return team;
            }
        }
        return null;
    }


    public static Player findPlayerByName(String playerName) {
        List<Player> players = loadPlayers();
        for (Player player : players) {
            if (player.name().equalsIgnoreCase(playerName)) {
                return player;
            }
        }
        return null;
    }

    public static void addMatchResult(String homeTeam, String awayTeam, int homeGoals, int awayGoals, String date) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LEAGUE_FILE, true))) {
            writer.println(homeTeam + "," + awayTeam + "," + homeGoals + "," + awayGoals + "," + date);
        } catch (IOException e) {
            System.out.println("Error saving match result: " + e.getMessage());
        }
    }

    public static List<Match> loadMatches() {
        List<Match> matches = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(LEAGUE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String homeTeam = parts[0].trim();
                    String awayTeam = parts[1].trim();
                    int homeGoals = Integer.parseInt(parts[2].trim());
                    int awayGoals = Integer.parseInt(parts[3].trim());
                    String date = parts[4].trim();
                    matches.add(new Match(homeTeam, awayTeam, homeGoals, awayGoals, date));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading league file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing match goals: " + e.getMessage());
        }
        return matches;
    }

    public static Map<String, Integer> calculateTeamPoints() {
        Map<String, Integer> teamPoints = new HashMap<>();
        List<Match> matches = loadMatches();

        List<Team> teams = loadTeams();
        for (Team team : teams) {
            teamPoints.put(team.teamName(), 0);
        }

        for (Match match : matches) {
            String homeTeam = match.homeTeam();
            String awayTeam = match.awayTeam();
            int homeScore = match.homeScore();
            int awayScore = match.awayScore();

            if (homeScore > awayScore) {
                teamPoints.put(homeTeam, teamPoints.getOrDefault(homeTeam, 0) + 3);
            } else if (homeScore < awayScore) {
                teamPoints.put(awayTeam, teamPoints.getOrDefault(awayTeam, 0) + 3);
            } else {
                teamPoints.put(homeTeam, teamPoints.getOrDefault(homeTeam, 0) + 1);
                teamPoints.put(awayTeam, teamPoints.getOrDefault(awayTeam, 0) + 1);
            }
        }

        return teamPoints;
    }

    public static List<Map.Entry<String, Integer>> getLeagueStandings() {
        Map<String, Integer> teamPoints = calculateTeamPoints();
        List<Map.Entry<String, Integer>> standings = new ArrayList<>(teamPoints.entrySet());

        // Sort by points in descending order
        standings.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        return standings;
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
