import java.util.Scanner;

public class CheckOutJava
{
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            double totalCost = 0.0;
            boolean moreItems = true;

            System.out.println("Welcome to the $10 Store!");
            System.out.println("Enter item prices between $0.50 and $10.00.\n");

            do {
                double price = SafeInput.getRangedDouble(in, "Enter the price of your item", 0.50, 10.00);
                totalCost += price;

                moreItems = SafeInput.getYNConfirm(in, "Do you have more items (Y/N)?");
            } while (moreItems);

            System.out.printf("\nYour total cost is: $%.2f%n", totalCost);
        }
    }
