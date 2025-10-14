import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("\nWelcome to Soccer");
        System.out.println("--------------------------------");

        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n⚽=== Soccer Menu ===⚽");
            for (MenuOption mo : MenuOption.values()) {
                System.out.println(mo.option + ". " + mo.description);
            }

            System.out.print("Select an option: ");
            int option = input.nextInt();

            MenuOption selected = MenuOption.fromOption(option);
            if (selected == null) {
                System.out.println("Invalid option. Please try again.");
            } else if (selected == MenuOption.EXIT) {
                System.out.println("Exiting the program. Goodbye!");
                running = false;
            } else {
                selected.action.accept(input);
            }
        }

        input.close();
    }
}