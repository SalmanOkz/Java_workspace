package onceagain;

import java.util.Scanner;
public class Start {
	public static void main(String[] arg0){
		double[] IUList = {1.9, 6.9, 3.4, 3.5};

	      // Print all the array elements
	for (int i = 0; i < IUList.length; i++) {
	System.out.println(IUList[i] + " ");
	      }

	      // Summing all elements
	double total = 0;
	for (int i = 0; i < IUList.length; i++) {
	total += IUList[i];
	      }
	System.out.println("Total is " + total);

	      // Finding the largest element
	double max = IUList[0];
	for (int i = 1; i < IUList.length; i++) {
	if (IUList[i] > max) max = IUList[i];
	      }
	System.out.println("Max is " + max);  
	   }
	

	}


	
	/*
	 * 
	 
	 
	
	public void insertion(int [] LA, int N , int k , int VAL ){
		int J=N;
		while (J<=k){
			LA[J+1]= LA[J];
			J = J-1;
		}
		LA[k]=VAL;
		N=N+1;
		int i = 0;
		while (i<=N){
			System.out.println(LA[i]);
			i = i+1;
		}
	}
	
	public static void main(String[] args) {
		int [] arr = new int[10];
		insertion{arr,6,4,100};
		
		
		
	}

	}

		
		/*
		 * double Array[] = {3.33,4.55,2.00};
		for (double i=0 ; i <=Array.length ; i++){
		
		System.out.println("Array is " +   Array[(int) i]);
		}
			}
		 * Scanner sc = new Scanner(System.in);
		//System.out.println("Enter number of Arrays :   ");
		//int row = sc.nextInt();
		double size = sc.nextDouble();
		
		double[] myArray  = new double[(int) size];
		System.out.println("arrays is "+ myArray[2]);
		
		
		
		sc.close();
		
		
		
		 * int colls = sc.nextInt();
		
		for (int i=1 ; i>=colls;i++){
			
			
			for(int j=1; j>=colls - i;j++){
				System.out.println("");
			}
			for (int k = 1; k <= i * 2 - 1; k++) {
                System.out.print("*");
				
			}
			
			System.out.println();
		}
		sc.close();
		
		
		 * Syst em.out.println("Enter the table you want:  ");
		int a = sc.nextInt();
		System.out.println("Enter the table upto:  ");
		int b = sc.nextInt();
		
		for (int i = a ; i<=b ; i++){
			System.out.println("Multiplication table "+i+":");
			for(int j=1 ; j<= 20 ; j++){
				System.out.println(i+ "x"+ j +"="+(i*j));
			}System.out.println();
		}
		
		sc.close();
		 * static double x;
	static double x2;
	static double b;
	static double a;
	static double c;
		 * Scanner quad = new Scanner(System.in);
		
		System.out.println("Enter the value of x:   ");
		a = quad.nextDouble();
		
		System.out.println("Enter the value of b:   ");
		b= quad.nextDouble();

		System.out.println("Enter the value of c:   ");
		c= quad.nextDouble();
		
		double discriminent = b*b - 4*a*c;
		
		if ( discriminent > 0 ){
			x = (-b + Math.sqrt( discriminent))/ 2*a;
			x2 = (-b - Math.sqrt( discriminent))/ 2*a;
			
			System.out.println("either=   "+ x);
			System.out.println("or=       "+ x2);
			
		}else if( discriminent == 0){
			System.out.println("plz enter the values correctly:  ");
		}
		
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your name");
		name = sc.nextLine();
		
		
		System.out.println("Enter you English test marks:  ");
		test = sc.nextInt();
		
		
		
		if (test <= 30){
			System.out.println("better luck next time:   " + name + "  try again");
		}else{
			System.out.println("Conratulation:    "+ name + "    You have cleared the exam");
		}
		
	
		double Equation,x;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of x:   ");
		
		x = sc.nextDouble();
		
		Equation = 4*x*x*x*x + 3*Math.sin(230*x)+4*Math.cos(220*x);
		
		System.out.println(+ Equation);
		
		
		Equation = -(b) (+&&- )
				System.out.println();
		int C, M;
		float D,x;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter a:  ");
		int a1 = scanner.nextInt();

		System.out.println("Enter b:  ");
		int b1 = scanner.nextInt();

		C = b1 + a1;
		M = b1 * a1;
		D = b1 / a1;
		x = -(b1*b1) - 4*a1*C;
		System.out.println(+C);
		System.out.println(+M);
		System.out.println(+D);

		System.out.println(+x);
		*/

		/*
		 * Scanner scanner = new Scanner(System.in);
		 * System.out.println("Please Enter your First Name:"); String
		 * userFirstName = scanner.nextLine();
		 * 
		 * 
		 * Scanner scanner2 = new Scanner(System.in);
		 * System.out.println("Please Enter your Second Name:"); String
		 * userLastName = scanner.nextLine();
		 * 
		 * 
		 * Scanner scanner3 = new Scanner(System.in);
		 * System.out.println("Please Enter your Contect Number:"); String
		 * contect = scanner.nextLine();
		 * 
		 * Scanner scanner4 = new Scanner(System.in);
		 * System.out.println("Please Enter your CNIC:"); String CNIC =
		 * scanner.nextLine();
		 * 
		 * 
		 * Scanner scanner5 = new Scanner(System.in);
		 * System.out.println("Please Enter your CNIC:"); String Address =
		 * scanner.nextLine();
		 * 
		 * 
		 * System.out.println("UseFirstrname  is:       " + userFirstName);
		 * System.out.println("UseLastrname  is:        " + userLastName);
		 * System.out.println("UserContectis  is:       " + contect);
		 * System.out.println("UserCNIC  is:            " + CNIC);
		 * System.out.println("UserAddress  is:         " + Address);
		 */

	