import java.util.Scanner;

public class BirthDatetime {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // Get year, month
        int year = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);

        // Determine number of days in the chosen month
        int daysInMonth;
        switch (month) {
            case 2: // February
                daysInMonth = 29; // ignoring leap years for simplicity
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;
            default:
                daysInMonth = 31;
        }

        int day = SafeInput.getRangedInt(in, "Enter your birth day", 1, daysInMonth);
        int hour = SafeInput.getRangedInt(in, "Enter your birth hour (24-hour format)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);

        System.out.println();
        System.out.println("You were born on " + month + "/" + day + "/" + year +
                " at " + hour + ":" + (minute < 10 ? "0" + minute : minute));
    }
}
