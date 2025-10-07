public class Aryy {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] arr = {3, 5, 6, 78, 6};

    public static void main(String[] args) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < max)
                max = arr[i];
        }
        printArr(arr);
        System.out.println("Maximum value in the array: " + max);
    }
}
