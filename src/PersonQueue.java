/**
 * PersonQueue.java
 * A custom Queue ADT that stores Person objects using a resizable array as
 * the underlying data structure. Supports standard queue operations
 * (enqueue, dequeue, peek, isEmpty, size) and two quick sort based sorting
 * methods that reorder the queue's contents by last name or by age, both
 * in descending order.
 */
public class PersonQueue {

    // ===================================================================
    // FIELDS
    // ===================================================================

    private Person[] elements;   // backing array that stores the queued Person objects
    private int size;            // current number of Person objects in the queue
    private static final int INITIAL_CAPACITY = 5;   // starting size of the backing array

    // ===================================================================
    // CONSTRUCTOR
    // ===================================================================

    /**
     * Constructs an empty PersonQueue with an initial backing array capacity.
     */
    public PersonQueue() {
        elements = new Person[INITIAL_CAPACITY];   // allocate initial backing array
        size = 0;                                  // queue starts empty
    }

    // ===================================================================
    // CORE QUEUE OPERATIONS
    // ===================================================================

    /**
     * Adds a Person to the back of the queue. Resizes the backing array
     * if it is at full capacity.
     * @param person the Person to add to the queue
     */
    public void enqueue(Person person) {
        if (size == elements.length) {   // check if backing array is full
            resize();                    // double the backing array's capacity
        }
        elements[size] = person;   // place new person at the next open index
        size++;                    // increase the count of queued people
    }

    /**
     * Removes and returns the Person at the front of the queue.
     * @return the Person that was at the front of the queue, or null if the queue is empty
     */
    public Person dequeue() {
        if (isEmpty()) {          // guard against removing from an empty queue
            return null;          // nothing to remove
        }
        Person front = elements[0];   // capture the front person before shifting
        for (int i = 0; i < size - 1; i++) {   // shift every remaining element left by one
            elements[i] = elements[i + 1];     // move element into the previous index
        }
        elements[size - 1] = null;   // clear the now-duplicate last reference
        size--;                      // decrease the count of queued people
        return front;                // return the removed person
    }

    /**
     * Returns, without removing, the Person at the front of the queue.
     * @return the Person at the front of the queue, or null if the queue is empty
     */
    public Person peek() {
        if (isEmpty()) {   // guard against peeking an empty queue
            return null;   // nothing to return
        }
        return elements[0];   // return the front person without removing it
    }

    /**
     * Checks whether the queue currently holds any people.
     * @return true if the queue is empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;   // queue is empty when no elements are stored
    }

    /**
     * Returns the number of people currently in the queue.
     * @return the current queue size
     */
    public int size() {
        return size;   // return the current element count
    }

    // ===================================================================
    // HELPER: RESIZE
    // ===================================================================

    /**
     * Doubles the capacity of the backing array when it becomes full.
     */
    private void resize() {
        Person[] newElements = new Person[elements.length * 2];   // create a larger array
        for (int i = 0; i < size; i++) {         // copy every existing element over
            newElements[i] = elements[i];         // preserve original queue order
        }
        elements = newElements;   // replace the old backing array with the new one
    }

    // ===================================================================
    // DISPLAY
    // ===================================================================

    /**
     * Prints the current contents of the queue from front to back.
     */
    public void displayQueue() {
        if (isEmpty()) {                               // handle the empty queue case
            System.out.println("The queue is empty."); // nothing to display
            return;                                     // exit early
        }
        for (int i = 0; i < size; i++) {                // loop through every queued person
            System.out.println((i + 1) + ". " + elements[i].toString());   // print position and details
        }
    }

    // ===================================================================
    // QUICK SORT: DESCENDING BY LAST NAME
    // ===================================================================

    /**
     * Sorts the queue's contents in descending order by last name using quick sort.
     */
    public void sortByLastNameDescending() {
        quickSortByLastName(0, size - 1);   // kick off recursive quick sort across the full array
    }

    /**
     * Recursively applies quick sort to the backing array using last name as the sort key.
     * @param low  the starting index of the current partition
     * @param high the ending index of the current partition
     */
    private void quickSortByLastName(int low, int high) {
        if (low < high) {   // base case: a partition of size 1 or less is already sorted
            int pivotIndex = partitionByLastName(low, high);   // partition and get pivot's final index
            quickSortByLastName(low, pivotIndex - 1);          // recursively sort the left partition
            quickSortByLastName(pivotIndex + 1, high);         // recursively sort the right partition
        }
    }

    /**
     * Partitions the backing array by last name for descending order, using the
     * last element in the range as the pivot (Lomuto partition scheme).
     * @param low  the starting index of the current partition
     * @param high the ending index of the current partition
     * @return the final sorted index of the pivot element
     */
    private int partitionByLastName(int low, int high) {
        String pivot = elements[high].getLastName();   // choose the last element's last name as pivot
        int i = low - 1;                                // tracks the boundary of the "greater or equal" region

        for (int j = low; j < high; j++) {                          // scan across the current partition
            if (elements[j].getLastName().compareTo(pivot) >= 0) {  // descending: keep larger/equal names left
                i++;                                                // expand the greater-or-equal region
                swap(i, j);                                         // move the qualifying element into place
            }
        }
        swap(i + 1, high);   // place the pivot into its correct sorted position
        return i + 1;        // return the pivot's final index
    }

    // ===================================================================
    // QUICK SORT: DESCENDING BY AGE
    // ===================================================================

    /**
     * Sorts the queue's contents in descending order by age using quick sort.
     */
    public void sortByAgeDescending() {
        quickSortByAge(0, size - 1);   // kick off recursive quick sort across the full array
    }

    /**
     * Recursively applies quick sort to the backing array using age as the sort key.
     * @param low  the starting index of the current partition
     * @param high the ending index of the current partition
     */
    private void quickSortByAge(int low, int high) {
        if (low < high) {   // base case: a partition of size 1 or less is already sorted
            int pivotIndex = partitionByAge(low, high);   // partition and get pivot's final index
            quickSortByAge(low, pivotIndex - 1);          // recursively sort the left partition
            quickSortByAge(pivotIndex + 1, high);         // recursively sort the right partition
        }
    }

    /**
     * Partitions the backing array by age for descending order, using the
     * last element in the range as the pivot (Lomuto partition scheme).
     * @param low  the starting index of the current partition
     * @param high the ending index of the current partition
     * @return the final sorted index of the pivot element
     */
    private int partitionByAge(int low, int high) {
        int pivot = elements[high].getAge();   // choose the last element's age as pivot
        int i = low - 1;                        // tracks the boundary of the "greater or equal" region

        for (int j = low; j < high; j++) {          // scan across the current partition
            if (elements[j].getAge() >= pivot) {    // descending: keep larger/equal ages left
                i++;                                 // expand the greater-or-equal region
                swap(i, j);                           // move the qualifying element into place
            }
        }
        swap(i + 1, high);   // place the pivot into its correct sorted position
        return i + 1;        // return the pivot's final index
    }

    // ===================================================================
    // HELPER: SWAP
    // ===================================================================

    /**
     * Swaps the Person objects located at the two given indices in the backing array.
     * @param indexA the first index
     * @param indexB the second index
     */
    private void swap(int indexA, int indexB) {
        Person temp = elements[indexA];        // temporarily hold the first person
        elements[indexA] = elements[indexB];   // move second person into first slot
        elements[indexB] = temp;               // move held first person into second slot
    }
}