package Collections.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Assignment1 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("Item 1");
		list.add("Item 2");
		list.add("Item 3");
		list.add("Item 4");
		
		printAll(list);
	}

	public static void printAll(List<String> list) {
		Iterator<String> itr = list.iterator();
		
		while (itr.hasNext())
			System.out.println(itr.next());
	}
}