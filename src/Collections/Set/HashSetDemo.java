package Collections.Set;

import java.util.*;
public class HashSetDemo {
	static HashSet set=new HashSet<>();
	static boolean addCountry(String CountryName) {
		set.add(CountryName);
		return true;
	}
	static String findCountry(String CountryName) {
		if(set.contains(CountryName)) {
			return CountryName;
		}
		else {
			return "Country Not Found";
		}
	}
	static void printAllCountries() {
		System.out.println("---------------------");
		//using iterator
		Iterator itr=set.iterator();
		System.out.println("Elements of set using iterator are:");
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("---------------------");
		//using enumeration
		Enumeration enm= Collections.enumeration(set);
		System.out.println("Elements of set using enumeration are:");
		while(enm.hasMoreElements()) {
			System.out.println(enm.nextElement());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		addCountry("India");
		addCountry("Pakistan");
		addCountry("SriLanka");
		addCountry("Pakistan");
		System.out.println(findCountry("India"));
		printAllCountries();
		
		
		
	}
}
