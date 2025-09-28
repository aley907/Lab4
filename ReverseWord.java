import java.util.Scanner; 

/**
 * Program Description
 * 1) Reads a line of words from the user, separated by spaces.
 * 2) Determines for each word whether it possesses the property: 
 * (first letter moved to end) and (result spelled backward) == (original word).
 * 3) Halts processing when the word "quit" is encountered.
 * 4) Prohibits the use of StringBuffer/StringBuilder reverse methods.
 * @author Alexander Ley, aley@student.sdccd.edu
 * @version v1.0
 * @since 2025-09-28
 */

public class ReverseWord {
    public static void main (String[] args) {
        
        Scanner keyboard = new Scanner(System.in);
        String yesNo = "";

        do { 
            // vars section
            String word = "";
            String remaining = "";
            String combined = "";
            String flipped = "";
            char firstLetter;

            System.out.println("Enter words separated by a space ending with the word quit:");

            // Get the first word before the while loop test
            // Force to lowercase to handle case-insensitive comparisons against "quit"
            word = keyboard.next().toLowerCase(); 

            // while loop (pit) looking for the word quit, since we don't want "quit' to work, think ! here
            while (!word.equals("quit")) { 
                // on each pass through the while loop, clear combined and flipped
                combined = ""; // NOTE-This is 2 "s without a space.
                flipped = "";

                // get firstLetter
                firstLetter = word.charAt(0);

                // get remaining, think substring here
                remaining = word.substring(1);

                // set combined to remaining + firstLetter
                combined = remaining + firstLetter;

                // for loop to reverse combined and set to flipped.
                // Start with right most letter (char) in combined (index length-1)
                // and add char to flipped, decrement for loop, and stop when no more chars left (when you reach 0)
                for (int i = combined.length() - 1; i >= 0; i--) {
                    // use something like this in the for loop, flipped+=combined.charAt(i);
                    flipped += combined.charAt(i);
                }

                // Test to see if flipped is same as word. HINT-Since strings, must use equals()
                if (flipped.equals(word)) {
                    // Print out <word> works
                    System.out.println(word + " works");
                } else {
                    // Print out <word> does not work
                    System.out.println(word + " does not work");
                }

                // get next word that while boolean will test (HINT-use same statement just before while loop)
                word = keyboard.next().toLowerCase(); 
            } // end while

            // Optional do while, print msg to process another line (ie type yes)
            System.out.print("Enter yes to process another line? ");
            yesNo = keyboard.next();

        } while (yesNo.equalsIgnoreCase("yes")); // while to see if desired input was word to repeat, .use equalsIgnoreCase());

        keyboard.close(); // Close the scanner when done
    } 
} 