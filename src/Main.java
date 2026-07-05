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
            System.out.print("First name: ");
            String firstName = scanner.nextLine();            // read first name
            System.out.print("Last name: ");
            String lastName = scanner.nextLine();              // read last name
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine());    // read and convert age to an int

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
}