public class CommunityPotluck {

    public static void main(String[] args) {
        // Community potluck represented as a 2D array
        String[][] potluckArray = {
                {"Lasagna", "Garlic Bread"},
                {"Chocolate Cake"},
                {"Salad", "Fruit Platter", "Cheese Board"},
                {"Chicken Curry", "Rice", "Naan"}
                // ... more rows representing different contributors
        };

        // Display contributions
        displayPotluckContributions(potluckArray);

        // Find and display the total number of dishes
        int totalDishes = calculateTotalDishes(potluckArray);
        System.out.println("Total number of dishes: " + totalDishes);
    }

    // Function to display potluck contributions
    public static void displayPotluckContributions(String[][] potluckArray) {
        System.out.println("Potluck Contributions:");
        for (int i = 0; i < potluckArray.length; i++) {
            System.out.print("Anus " + (i + 1) + ": ");
            for (int j = 0; j < potluckArray[i].length; j++) {
                System.out.print(potluckArray[i][j] + ", ");
            }
            System.out.println();
        }
    }

    // Function to calculate the total number of dishes
    public static int calculateTotalDishes(String[][] potluckArray) {
        int totalDishes = 0;
        for (int i = 0; i < potluckArray.length; i++) {
            totalDishes += potluckArray[i].length;
        }
        return totalDishes;
    }
}
