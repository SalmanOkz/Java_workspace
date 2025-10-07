import java.util.ArrayList;


public class AddArr {

	public static void main(String[] args) {
		ArrayList<Integer> poyo = new ArrayList<Integer>();
		
		int[] arr = {2,3,4,5,6,7,8};
		for (int i=0; i<arr.length;i++){
			int sum = i + arr[i];
			System.out.println("sum is: "+ sum);
			
		}

	}

}
