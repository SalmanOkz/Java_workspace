
public class ArrayStructure {

	    public static void main(String[] args) {
	        // Assuming 7 students, 5 exams, and 2 parts per exam
	        int numStudents = 7;
	        int numExams = 5;
	        int numParts = 2;

	        // Initialize a three-dimensional array to store scores
	        int[][][] scores = new int[numStudents][numExams][numParts];

	        // Populate scores with example values (you can replace this with actual data)
	        initializeScores(scores);

	        // Display total scores for each student
	        displayTotalScores(scores);
	    }

	    // Function to initialize scores with example values (replace with actual data)
	    private static void initializeScores(int[][][] scores) {
	        for (int i = 0; i < scores.length; i++) {
	            for (int j = 0; j < scores[i].length; j++) {
	                for (int k = 0; k < scores[i][j].length; k++) {
	                    // Replace this with actual scores or use user input
	                    scores[i][j][k] = (int) (Math.random() * 100);
	                }
	            }
	        }
	    }

	    // Function to calculate and display total scores for each student
	    private static void displayTotalScores(int[][][] scores) {
	        for (int i = 0; i < scores.length; i++) {
	            int totalScore = 0;
	            for (int j = 0; j < scores[i].length; j++) {
	                for (int k = 0; k < scores[i][j].length; k++) {
	                    totalScore += scores[i][j][k];
	                }
	            }
	            System.out.println("Total score for Student " + (i + 1) + ": " + totalScore);
	        }
	    }
	}


