package Inheritance;

class Person {
	   private String name;
	public Person(String name) {
		super();
		this.name = name;
	}
	public String getName() {
		return name;
	  }
	}
class Employee extends Person {
    private double annualsalary;
    private int yearOfStart;
    private String nationalInsuranceNo;
	public Employee(String name, double annualsalary, int yearOfStart, String nationalInsuranceNo) {
		super(name);
		this.annualsalary = annualsalary;
		this.yearOfStart = yearOfStart;
		this.nationalInsuranceNo = nationalInsuranceNo;
	}
	public double getAnnualsalary() {
		return annualsalary;
	}
	public int getYearOfStart() {
		return yearOfStart;
	}
	public String getNationalInsuranceNo() {
		return nationalInsuranceNo;
	}

}


public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e = new Employee("Alice",2000000, 2015, "987654321");
		
		System.out.println("Details of Employee:");
		System.out.println("Name: " + e.getName());
		System.out.println("Year Of Starting: " + e.getYearOfStart());
		System.out.println("Annual Salary: " + e.getAnnualsalary());
		System.out.println("Insurance Number: " + e.getNationalInsuranceNo());
	}

}

/*OUTPUT FOR ABOVE PROGRAM WILL BE

Details of Employee:
Name: Alice
Year Of Starting: 2015
Annual Salary: 2000000.0
Insurance Number: 987654321

*/