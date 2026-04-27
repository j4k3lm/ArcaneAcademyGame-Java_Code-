import java.util.Scanner;

public class GameEngine {
    private Player player;
    private EventManager eventManager;
    private AuthService authService = new AuthService();
    private Scanner scanner = new Scanner(System.in);

    public void startGame() {
        while (player == null) {
            System.out.println("\n===== ARCANE ACADEMY MENU =====");
            System.out.println("1. Sign Up");
            System.out.println("2. Log In");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    authService.signUp();
                    break;

                case "2":
                    player = authService.logIn();

                    if (player != null) {
                        player.displayStats();

                        eventManager = new EventManager(player);

                        StoryAnimator.animate("ARCANE ACADEMY: LOST MAGIC");

                        eventManager.startLevel1();
                    }
                    break;

                case "3":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}