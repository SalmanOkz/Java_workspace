package pakisatan;



public class Employee extends Person{
	
	String office, datehired;
	double sal;

	Employee(String name, String address, String phoneno, String office, String datehired, double sal){
		super();
		this.office = office;
		this.datehired = datehired;
		this.sal = sal;
	}
	void PrintInfo() {
		super.PrintInfo();
		System.out.println("Office : "+ office);
		System.out.println("Date hired : "+ datehired);
		
	}

}