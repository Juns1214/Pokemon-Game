import java.util.Scanner;

public class Game {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        try {
            Game_Method start = new Game_Method();
            start.setToken(5);
            System.out.println("You have " + start.getToken() + " tokens");
            start.giveStartingPokemon();


            boolean exit = false;
            while (!exit) {
                System.out.println("What would you like to do?");
                System.out.println("1. Catch Pokemon");
                System.out.println("2. Battle");
                System.out.println("3. Display caught Pokemon");
                System.out.println("4. Display your items");
                System.out.println("5. Visit Healing Center");
                System.out.println("6. Exit");
                System.out.println("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        start.catchPokemon();
                        break;
                    case 2:
                        start.battle();
                        break;
                    case 3:
                        start.displayCaughtPokemon();
                        break;
                    case 4:
                    	start.displayItems();
                    	break;
                    case 5:
                    	start.Healing_Pokemon();
                    	break;
                    case 6:
                        System.out.println("Thank you for playing!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please choose a valid option.");
                        break;
                }
            }
        } finally {
            scanner.close();
        }

	}

}
