import java.util.Scanner;

/**
 * Main.java
 *
 * Prompts the user to add five people to a custom PersonQueue, displays the original
 * queue contents, then sorts and displays the queue in descending order by
 * last name and again in descending order by age using quick sort.
 */
public class Main {

    /**
     * Program entry point. Collects five people from the user, displays the
     * queue, then displays it sorted two different ways.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   // scanner for reading user input
        PersonQueue queue = new PersonQueue();      // custom queue to hold the five people

        // ===============================================================
        // STEP 1: Prompt the user to add five people to the queue
        // ===============================================================
        System.out.println("Enter information for 5 people to add to the queue.");
        for (int i = 1; i <= 5; i++) {                       // loop exactly five times
            System.out.println("\nPerson " + i + ":");       // label which person is being entered
            String firstName = readValidName(scanner, "First name");   // validated first name
            String lastName = readValidName(scanner, "Last name");      // validated last name
            int age = readValidAge(scanner);                            // validated age

            queue.enqueue(new Person(firstName, lastName, age));   // build and enqueue the new Person
        }

        // ===============================================================
        // STEP 2: Display the original contents of the queue
        // ===============================================================
        System.out.println("\nOriginal Queue Contents (in order entered):");
        queue.displayQueue();   // print the queue in insertion order

        // ===============================================================
        // STEP 3: Sort and display the queue in descending order by last name
        // ===============================================================
        queue.sortByLastNameDescending();   // run quick sort keyed on last name
        System.out.println("\nQueue Sorted Descending by Last Name:");
        queue.displayQueue();               // print the newly sorted queue

        // ===============================================================
        // STEP 4: Sort and display the queue in descending order by age
        // ===============================================================
        queue.sortByAgeDescending();   // run quick sort keyed on age
        System.out.println("\nQueue Sorted Descending by Age:");
        queue.displayQueue();          // print the newly sorted queue

        scanner.close();   // close the scanner since input collection is complete
    }

    // ===================================================================
    // HELPER: VALIDATED NAME INPUT
    // ===================================================================

    /**
     * Prompts the user for a name field and validates that the input
     * contains only letters, optionally separated by a single space,
     * hyphen, or apostrophe (to allow names like "Mary-Jane" or
     * "O'Brien"). Rejects blank input and input that is purely numeric
     * or contains other symbols, reprompting until valid input is given.
     *
     * @param scanner    the Scanner used to read user input
     * @param fieldLabel the label to display in the prompt (e.g. "First name")
     * @return a validated name containing letters only
     */
    private static String readValidName(Scanner scanner, String fieldLabel) {
        while (true) {                                    // loop until valid input is received
            System.out.print(fieldLabel + ": ");
            String input = scanner.nextLine().trim();       // read and trim surrounding whitespace

            if (input.matches("[A-Za-z]+([-' ][A-Za-z]+)*")) {   // letters only, allows compound names
                return input;   // valid name, safe to return
            }

            System.out.println("\"" + input + "\" is not a valid " + fieldLabel.toLowerCase()
                    + ". Please use letters only.");   // reject and explain why
        }
    }

    // ===================================================================
    // HELPER: VALIDATED AGE INPUT
    // ===================================================================

    /**
     * Prompts the user for an age and validates that the input is a
     * non-negative whole number. Reprompts the user if the input is not
     * a valid integer or if it is negative.
     *
     * @param scanner the Scanner used to read user input
     * @return a validated, non-negative integer age
     */
    private static int readValidAge(Scanner scanner) {
        while (true) {                              // loop until valid input is received
            System.out.print("Age: ");
            String input = scanner.nextLine();       // read raw input as a string

            try {
                int age = Integer.parseInt(input);   // attempt to convert input to an int

                if (age < 0) {                       // guard against negative ages
                    System.out.println("Age cannot be negative. Please try again.");
                    continue;                        // reprompt without exiting the loop
                }

                return age;   // valid, non-negative integer, safe to return

            } catch (NumberFormatException e) {      // input was not a whole number
                System.out.println("\"" + input + "\" is not a valid number. Please enter an integer.");
            }
        }
    }
}