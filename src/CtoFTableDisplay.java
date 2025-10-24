public class CtoFTableDisplay {

    public static void main(String[] args) {

        // Print table header
        System.out.printf("%-10s %10s%n", "Celsius", "Fahrenheit");
        System.out.println("----------------------------");

        // Loop from -100°C to 100°C
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c); // call the conversion method
            System.out.printf("%-10d %10.2f%n", c, f);
        }
    }

    // Static method to convert Celsius to Fahrenheit
    public static double CtoF(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
