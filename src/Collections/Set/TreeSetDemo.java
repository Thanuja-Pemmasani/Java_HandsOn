package Collections.Set;

import java.util.*;
public class TreeSetDemo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		TreeSet<String> ts=new TreeSet<>();
		ts.add("Kohli");
		ts.add("Rohith");
		ts.add("Dhoni");
		ts.add("Yuvraj");
		System.out.println("Original tree set: "+ts);
		Iterator it=ts.descendingIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("\nEnter the element to check: ");
		String s=sc.nextLine();
		if(ts.contains(s)) {
			System.out.println(s+" exists in the TreeSet");
		}
		else {
			System.out.println(s+" does not exist in the TreeSet");
		}
	}
}
