import java.util.Scanner;

public class DevTest
////    {
//        public static void main(String[] args)
////        {
//            Scanner in = new Scanner(System.in);
//            String firstName = "";
//            String lastName = "";
//            firstName = SafeInput.getNonZeroLenString(in, "Enter your first name");
//            lastName = SafeInput.getNonZeroLenString(in, "Enter your last name");
//            System.out.println("\nYour full name is: " + firstName + " " + lastName);
//
//

//{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//
//        // Prompt user for favorite integer and double using SafeInput
//        int favInt = SafeInput.getInt(in, "Enter your favorite integer");
//        double favDouble = SafeInput.getDouble(in, "Enter your favorite double");
//
//        System.out.println("\nYour favorite integer is: " + favInt);
//        System.out.println("Your favorite double is: " + favDouble);
//    }
//}
//{
//    public static void main(String[] args)
//{
//    Scanner in = new Scanner(System.in);
//
//    // Get year, month
//    int year = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
//    int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
//
//    // Determine number of days in the chosen month
//    int daysInMonth;
//    switch (month) {
//        case 2: // February
//            daysInMonth = 29; // ignoring leap years for simplicity
//            break;
//        case 4: case 6: case 9: case 11:
//            daysInMonth = 30;
//            break;
//        default:
//            daysInMonth = 31;
//    }
//
//    int day = SafeInput.getRangedInt(in, "Enter your birth day", 1, daysInMonth);
//    int hour = SafeInput.getRangedInt(in, "Enter your birth hour (24-hour format)", 1, 24);
//    int minute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);
//
//    System.out.println();
//    System.out.println("You were born on " + month + "/" + day + "/" + year +
//            " at " + hour + ":" + (minute < 10 ? "0" + minute : minute));
//}
//}
//{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        double totalCost = 0.0;
//        boolean moreItems = true;
//
//        System.out.println("Welcome to the $10 Store!");
//        System.out.println("Enter item prices between $0.50 and $10.00.\n");
//
//        do {
//            double price = SafeInput.getRangedDouble(in, "Enter the price of your item", 0.50, 10.00);
//            totalCost += price;
//
//            moreItems = SafeInput.getYNConfirm(in, "Do you have more items (Y/N)?");
//        } while (moreItems);
//
//        System.out.printf("\nYour total cost is: $%.2f%n", totalCost);
//    }
////}
//{
//
//
//        /**
//         * @param args the command line arguments
//         */
//        public static void main(String[] args)
//        {
//            Scanner in = new Scanner(System.in);
//            String SSN = "";
//
//            SSN = getRegExString(in, "Enter your SSN", "\\d{3}-\\d{2}-\\d{4}");
//        }
//        public static String getRegExString(Scanner pipe, String prompt, String regExPattern)
//        {
//            String value = "";
//            boolean gotAValue = false;
//
//            do
//            {
//                // show the prompt
//                System.out.print(prompt + ": ");
//                // input the data
//                value = pipe.nextLine();
//                // test to see if it is correct
//                if(value.matches(regExPattern))
//                {
//                    // We have a match this String passes!
//                    gotAValue = true;
//                }
//                else
//                {
//                    System.out.println("\nInvalid input: " + value);
//                }
//
//            }while(!gotAValue);
//
//            return value;
//        }
//
//    }

//{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//
//        // Get SSN
//        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####): ", "^\\d{3}-\\d{2}-\\d{4}$");
//        System.out.println("You entered a valid SSN: " + ssn);
//
//        // Get UC Student M number
//        String mNumber = SafeInput.getRegExString(in, "Enter your M number (M#####): ", "^(M|m)\\d{5}$");
//        System.out.println("You entered a valid M number: " + mNumber);
//
//        // Get menu choice
//        String menuChoice = SafeInput.getRegExString(in, "Enter your menu choice [O/S/V/Q]: ", "^[OoSsVvQq]$");
//        System.out.println("You selected: " + menuChoice.toUpperCase());
//
//        in.close();
//    }
//}
{
    public static void main(String[] args) {
        SafeInput.prettyHeader("Message Centered Here");
    }
}

