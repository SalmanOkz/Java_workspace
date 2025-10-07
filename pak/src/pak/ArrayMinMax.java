package pak;

public class ArrayMinMax {

	public static void main(String[] args) {
		int [] num ={2,5,3,7,8,56};
		
		int smallest=findSmallestValue(num);
		int largest=findLargestValue(num);
		
		System.out.println("Smallest value" +smallest);
		System.out.println("Largest value" +largest);

	}

	

	private static int findSmallestValue(int[] array) {
		
		if(array==null || array.length==0 ){
			throw new IllegalArgumentException("Array is empty or null");
			
		}
		
		int smallest =array[0];
		for(int i =0;i<array.length;i++){
			if(array[i]<smallest){
				smallest=array[i];
			}
		}
		
		return smallest;
	}



	private static int findLargestValue(int[] array) {
		if(array==null  || array.length==0 ){
			
			throw new IllegalArgumentException("Arary is empty or null");
		}
		int largest= array[0];
		for(int i =1 ;i<array.length;i++){
			if(array[i]>largest){
				largest=array[i];
			}
		}
		return largest;
	}

}
