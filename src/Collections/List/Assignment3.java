package Collections.List;

import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Assignment3 {

	public static void main(String[] args) {
		
		Vector<Integer> vector=new Vector<Integer>();
		vector.addElement(10);
		vector.addElement(20);
		vector.addElement(30);
		vector.addElement(40);
		vector.addElement(50);
		vector.addElement(60);
		//using enumeration
		Enumeration<Integer> enum1=vector.elements();
		System.out.println("Elements of vector using enumeration are:");
		while(enum1.hasMoreElements()) {
			System.out.println(enum1.nextElement());
		}
		System.out.println("------------------------");
		//using Iteration
		Iterator<Integer> itr=vector.iterator();
		System.out.println("Elements of vector using Iterator are:");
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("------------------------");
		//using ListIterator
		ListIterator<Integer> iterator=vector.listIterator();
		System.out.println("Elements of vector using ListIterator are:");
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
}
