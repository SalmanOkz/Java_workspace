package pak;

public class bubbleSort {
	public static void arr(int array[]){
		for(int i = 0; i < array.length ; i++){
		System.out.println(array[i]+" ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		
		int array[] = {3,4,56,2,0};
		
		for(int i=0; i<array.length-1; i++){
			for(int j = 0 ; j<array.length-i-1; j++){
				if(array[j]<array[j-1]){
				int tempt = array[j];
				array[j]= array[j+1];
				array[j+1] = tempt;
				}
			}
		}
		arr(array);
		System.out.println("arra is "+ array);

	}

}
