import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correctUsername = "Rocky";
        String correctPassword = "huan123";
        
        int attempts = 0;
        boolean loggedIn = false;
        
        while (attempts < 3 && !loggedIn) {
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            
            // Show * for entered password length
            for (int i = 0; i < password.length(); i++) {
                System.out.print("*");
            }
            System.out.println();
            
            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login successful! Welcome, " + username + ".");
                loggedIn = true;
            } 
            
            else {
                attempts++;
                System.out.println("Incorrect username or password. Attempt " + attempts + " of 3.");
            }
        }
        
        if (!loggedIn) {
            System.out.println("Too many failed attempts. Access denied.");
        }
        sc.close();
    }
}
