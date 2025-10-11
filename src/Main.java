import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("\nWelcome to Soccer");
        System.out.println("--------------------------------");

        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n⚽=== Soccer Menu ===⚽");
            System.out.println("1. View All Players");
            System.out.println("2. View Team Info");
            System.out.println("3. Create Player");
            System.out.println("4. Create Team");
            System.out.println("5. Delete Player");
            System.out.println("6. Delete Team");
            System.out.println("7. Play a Match!");
            System.out.println("8. View League results");
            System.out.println("9. Exit");

            System.out.print("Select an option: ");
            int option = input.nextInt();
            switch (option) {
                case 1:
                    League.viewPlayers(input);
                    break;
                case 2:
                    League.viewTeams(input);
                    break;
                case 3:
                    League.createPlayer(input);
                    break;
                case 4:
                    League.createTeam(input);
                    break;
                case 5:
                    League.deletePlayer(input);
                    break;
                case 6:
                    League.deleteTeam(input);
                    break;
                case 7:
                    League.playMatch(input);
                    break;
                case 8:
                    League.leagueResults(input);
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