import java.util.Scanner;

/**
 * Purpose of this program is to ask user for a number written in f or F to convert from Fahr to Cel
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version 1.0
 * @since 9/27/25
 */

public class Temperature_Starter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            // Ask user for input
            System.out.print("Enter temperature followed by a space and then C or F: ");
            double temperature = input.nextDouble();
            char unit = input.next().charAt(0);

            // Conversion logic
            if (unit == 'F' || unit == 'f') {
                double celsius = (temperature - 32) * 5.0 / 9.0;
                System.out.printf("%.1f C\n", celsius);
            } else if (unit == 'C' || unit == 'c') {
                double fahrenheit = (temperature * 9.0 / 5.0) + 32;
                System.out.printf("%.1f F\n", fahrenheit);
            } else {
                System.out.println("Invalid unit. Please enter C or F.");
            }

            // Ask if they want to compute another
            System.out.print("Do you want to compute another temperature? (y/n): ");
            choice = input.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        input.close();
    }
}
