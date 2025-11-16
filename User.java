import java.util.Scanner;

public abstract class User {
    private String id;
    private String username;
    private String password;

    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public boolean authenticate(String enteredPassword, Scanner scanner) {
        if (this.password.equals(enteredPassword)) {
            //  MFA
            int mfaCode = (int) (Math.random() * 900000) + 100000; // Random 6-digit code
            System.out.println("MFA code sent: " + mfaCode);
            System.out.print("Enter MFA code: ");
            int enteredCode = scanner.nextInt();
            scanner.nextLine(); 
            return enteredCode == mfaCode;
        }
        return false;
    }

    public void updateProfile() {
        System.out.println("Profile updated for user: " + username);
    }

    public abstract void showMenu(HealthcareSystem system, Scanner scanner);

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
}