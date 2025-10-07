public class MultiDimensionalArrayExample {
    public static void main(String[] args) {
        // Declare and initialize a 2D array
        double[][] x = new double[5][5];

        // Populate the array with random double values
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                x[i][j] = (int)(Math.random()*1000); // Replace with your desired range or computation
            }
        }

        // Print the contents of the array
        System.out.println("Generated 2D Array:");
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + " ");
            }
            System.out.println();
        }
    }
}
