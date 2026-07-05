/**
 * Person.java
 * Represents a single person with a first name, last name, and age.
 * Used as the data element stored inside the PersonQueue
 */
public class Person {

    // ===================================================================
    // FIELDS
    // ===================================================================

    private String firstName;  // person's first name
    private String lastName;   // person's last name
    private int age;           // person's age in years

    // ===================================================================
    // CONSTRUCTOR
    // ===================================================================

    /**
     * Constructs a new Person with the given first name, last name, and age.
     * @param firstName the person's first name
     * @param lastName  the person's last name
     * @param age       the person's age
     */
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;   // store first name
        this.lastName = lastName;     // store last name
        this.age = age;               // store age
    }

    // ===================================================================
    // ACCESSORS
    // ===================================================================

    /**
     * Returns the person's first name.
     * @return the first name
     */
    public String getFirstName() {
        return firstName;   // return stored first name
    }

    /**
     * Returns the person's last name.
     * @return the last name
     */
    public String getLastName() {
        return lastName;    // return stored last name
    }

    /**
     * Returns the person's age.
     * @return the age in years
     */
    public int getAge() {
        return age;   // return stored age
    }

    // ===================================================================
    // DISPLAY
    // ===================================================================

    /**
     * Returns a formatted string representation of this person.
     * @return a string in the format "FirstName LastName (Age: X)"
     */
    @Override
    public String toString() {
        return firstName + " " + lastName + " (Age: " + age + ")";   // build display string
    }
}