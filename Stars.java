import java.util.Scanner;

/**
 * Program Description
 * 1) Prompts the user for a maximum width for the diamond pattern.
 * 2) Ensures the width is odd by incrementing it if an even number is entered.
 * 3) Uses nested loops to print the top half (pyramid) of the diamond.
 * 4) Uses nested loops to print the bottom half (inverted pyramid) of the diamond.
 * @author Alexander ley, aley@student.sdccd.edu
 * @version v1.0
 * @since 2025-09-27
 */

public class Stars { // Removed _Starter
    public static void main (String args[]){
        
        // vars section
        int width;      // Max width of stars (must be odd)
        int line;       // Controls the line number/height
        int spaces;     // Controls the number of spaces to print
        int stars;      // Controls the number of stars to print
        
        // Create Scanner object to get user input
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();
        keyboard.close();

        // test to see if width is even (width%2==0). If true increment width by 1. Ensures width is an odd number
        if (width % 2 == 0) {
            width++;
        }

        // The total number of lines in the top half (including the widest line) is (width + 1) / 2.
        int topHalfLines = (width + 1) / 2;

        System.out.println("\nDiamond Pattern (Max Width: " + width + ")");
        
        // ---------------------------------------------------------------------------------------
        
        // top half section (Pyramid shape)
        // line starts at 1 and goes up to topHalfLines
        // spaces starts at (topHalfLines - 1) and decreases by 1 each line
        for (line = 1, spaces = topHalfLines - 1; line <= topHalfLines; line++, spaces--) { 
            
            // Loop for spaces
            for (int i = 1; i <= spaces; i++) { 
                System.out.print(" ");
            }
            
            // Loop for stars
            // Stars pattern: 1, 3, 5, 7, ... which is (line * 2) - 1
            for (stars = 1; stars <= line * 2 - 1; stars++) { 
                System.out.print("*");
            }
            
            System.out.println(); // Newline
        }

        // ---------------------------------------------------------------------------------------

        // bottom half section (Inverted Pyramid shape)
        // lines start one less than largest line in top half (topHalfLines - 1), go down to 1
        // spaces start at 1 and increase by 1 each line
        for (line = topHalfLines - 1, spaces = 1; line > 0; line--, spaces++) { 
            
            // Loop for spaces
            for (int i = 1; i <= spaces; i++) { 
                System.out.print(" ");
            }
            
            // Loop for stars
            // Stars pattern is the same: (line * 2) - 1, producing decreasing odd numbers
            for (stars = 1; stars <= line * 2 - 1; stars++) { 
                System.out.print("*");
            }
            
            System.out.println(); // Newline
        }
    }  
} 