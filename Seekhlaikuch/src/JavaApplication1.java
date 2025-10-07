



public class JavaApplication1 {

    public static void insertion(int[] LA,int N,int k,int val)
    {
    	
        int J=N;
        while(J>=k)
        {
        LA[J+1]=LA[J];
        J=J-1;
        }
    LA[k]=val;
    N=N+1;
    int i=0;
    while(i<=N)
    {
        System.out.println(LA[i]);
        i=i+1;
    
    }
    
    }
    public static void main(String[] args) {
     int[] arr=new int[10];
     insertion(arr,6,4,100);
        
        
    }
    
}
