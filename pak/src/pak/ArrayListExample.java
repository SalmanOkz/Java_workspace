package pak;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        // Create an ArrayList of integers
        ArrayList<Integer> numbers = new ArrayList<>();
        // Append elements to the list using add(Object o) method
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // Insert an element at a specific index using add(int index, Object element) method
        numbers.add(2, 25);

        // Print the list
        System.out.println("ArrayList: " + numbers);

        // Get the element at a specific index using get(int index) method
        int elementAtIndex = numbers.get(3);
        System.out.println("Element at index 3: " + elementAtIndex);

        // Check if the list contains a specific element using contains(Object o) method
        boolean containsElement = numbers.contains(30);
        System.out.println("Contains 30? " + containsElement);

        // Find the index of a specific element using indexOf(Object o) method
        int indexOfElement = numbers.indexOf(40);
        System.out.println("Index of 40: " + indexOfElement);

        // Remove an element at a specific index using remove(int index) method
        int removedElement = numbers.remove(1);
        System.out.println("Removed element: " + removedElement);

        // Print the updated list
        System.out.println("ArrayList after removal: " + numbers);

        // Get the number of elements in the list using size() method
        int size = numbers.size();
        System.out.println("Size of ArrayList: " + size);

        // Convert ArrayList to an array using toArray(Object[] a) method
        Integer[] array = new Integer[numbers.size()];
        numbers.toArray(array);

        // Print the array
        System.out.print("Array from ArrayList: [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");

        // Clear the list using clear() method
        numbers.clear();

        // Print the list after clearing
        System.out.println("ArrayList after clearing: " + numbers);

        // Trim the capacity of the ArrayList using trimToSize() method
        ((ArrayList<Integer>) numbers).trimToSize();
    }
}
