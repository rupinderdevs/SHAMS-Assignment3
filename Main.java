import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HealthcareSystem system = new HealthcareSystem();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter username (or 'exit' to quit): ");
                String username = scanner.nextLine();
                if ("exit".equalsIgnoreCase(username)) break;

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                User user = system.login(username, password, scanner);
                if (user != null) {
                    user.showMenu(system, scanner);
                }
            }
        }
    }
}