import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Get SSN
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####): ", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("You entered a valid SSN: " + ssn);

        // Get UC Student M number
        String mNumber = SafeInput.getRegExString(in, "Enter your M number (M#####): ", "^(M|m)\\d{5}$");
        System.out.println("You entered a valid M number: " + mNumber);

        // Get menu choice
        String menuChoice = SafeInput.getRegExString(in, "Enter your menu choice [O/S/V/Q]: ", "^[OoSsVvQq]$");
        System.out.println("You selected: " + menuChoice.toUpperCase());

        in.close();
    }
}