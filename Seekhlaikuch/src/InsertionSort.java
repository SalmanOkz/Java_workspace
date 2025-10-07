import java.util.Scanner;

public class InsertionSort {

    public static void insertionSort(int[] array) {
        int n = array.length;

        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;

            // Move elements of array[0..i-1] that are greater than key to one position ahead of their current position
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    public static void printArray(int[] array) {
        int n = array.length;
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
        int[] array = {12, 11, 6, 5, 8};

        System.out.println("Original Array:");
        printArray(array);

        insertionSort(array);

        System.out.println("\nArray after Insertion Sort:");
        printArray(array);

        // Insert a value into the sorted array
        System.out.print("Enter a value to insert into the sorted array: ");
        int valueToInsert = scanner.nextInt();

        // Find the correct position for the new value in the sorted array
        int position = 0;
        while (position < array.length && valueToInsert > array[position]) {
            position++;
        }

        // Shift elements to the right to make space for the new value
        for (int i = array.length - 1; i > position; i--) {
            array[i] = array[i - 1];
        }

        // Insert the new value into the sorted position
        array[position] = valueToInsert;

        // Print the array after insertion
        System.out.println("\nArray after inserting " + valueToInsert + ":");
        printArray(array);
    
    }
}
