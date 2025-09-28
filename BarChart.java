import java.util.Random; 

/**
 * Program Description
 * 1) Generates three random integers between 0 and 999.
 * 2) Prints the value of the three random numbers.
 * 3) Prints a bar chart header.
 * 4) For each number, prints a star (*) for every 100 using a for loop and integer division.
 * 5) Prints "100 no stars" if the number is less than 100.
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version v1.0
 * @since 2025-09-28
 */
public class BarChart { 
    public static void main (String[] args) {
        
        ////vars section
        int first, second, third;

        ////generate and assign random numbers section
        //Create a Random object (ie generator)
        Random generator = new Random();
        
        // Use generator to create a random number btw 0 and 999 and assign to first. Do the same for second and third
        // nextInt(1000) generates an integer from 0 (inclusive) to 1000 (exclusive), which is 0-999.
        first = generator.nextInt(1000);
        second = generator.nextInt(1000);
        third = generator.nextInt(1000);
        
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        System.out.println(); // Print blank line

        //Print out NUMBER BAR CHART as a header
        System.out.println("NUMBER BAR CHART");
        
        // The core logic for stars is repeated for each number.
        
        // ----------------------------------------------------------------------
        // Print out "Number 1: " without a line break
        System.out.print("Number 1: ");
        
        if (first < 100) {
            // Print out "<100 no stars"
            System.out.print("<100 no stars");
        } else {
            // for loop that prints out stars for each 100. Take advantage of integer division here (first/100)
            // Example: 440 / 100 = 4. The loop runs 4 times.
            for (int i = 0; i < (first / 100); i++) {
                // Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
                System.out.print("*");
            }
        }
        System.out.println(); // Print line to get to a new line
        
        // ----------------------------------------------------------------------
        // Print out "Number 2: " without a line break
        System.out.print("Number 2: ");
        
        if (second < 100) {
            // Print out "<100 no stars"
            System.out.print("<100 no stars");
        } else {
            // for loop that prints out stars for each 100. Take advantage of integer division here (second/100)
            for (int i = 0; i < (second / 100); i++) {
                // Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
                System.out.print("*");
            }
        }
        System.out.println(); // Print line to get to a new line

        // ----------------------------------------------------------------------
        // Print out "Number 3: " without a line break
        System.out.print("Number 3: ");
        
        if (third < 100) {
            // Print out "<100 no stars"
            System.out.print("<100 no stars");
        } else {
            // for loop that prints out stars for each 100. Take advantage of integer division here (third/100)
            for (int i = 0; i < (third / 100); i++) {
                // Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
                System.out.print("*");
            }
        }
        System.out.println(); // Print line to get to a new line
        
    }
}