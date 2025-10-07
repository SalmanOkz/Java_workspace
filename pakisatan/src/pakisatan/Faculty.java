package pakisatan;

public class Faculty extends Employee {

	String officehrs;
	int rank;
	
	Faculty(String name, String address, String phoneno, String office, String datehired, double sal, String officehrs ){
		super(name , address, phoneno, office, datehired, sal);
		this.officehrs = officehrs;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Name : "+ name + "Office : "+ office;
	}
	
	
	void PrintInfo() {
		super.PrintInfo();
		System.out.println("Office hrs : "+ officehrs);
		System.out.println("Rank : "+ rank);
		
	}
}