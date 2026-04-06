package Collections.Set;

import java.util.*;
class MySalaryComparator implements Comparator<Employee>{
	public int compare(Employee e1,Employee e2) {
		return (int)e1.salary-(int)e2.salary;
	}
}
public class TreeSetDemo1 {
	static TreeSet<Employee> set=new TreeSet<Employee>(new MySalaryComparator());
	static boolean addEmployee(Employee emp) {
		set.add(emp);
		return true;
	}
	static void displayAllEmployees() {
		for(Employee e:set) {
			System.out.println(e.empID+" "+e.name+" "+e.salary);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    
		addEmployee(new Employee(101,"Akash",22000f));
		addEmployee(new Employee(102,"Vinay",20000f));
		addEmployee(new Employee(101,"Rajiv",25000f));
		displayAllEmployees();
	}
}
