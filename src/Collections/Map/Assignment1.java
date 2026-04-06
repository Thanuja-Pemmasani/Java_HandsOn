package Collections.Map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class Assignment1 {
	static HashMap<String, String> mapObj=new HashMap<String, String>();;
	
	public HashMap<String, String> saveCountryCapital(String CountryName, String capital) {
		mapObj.put(CountryName, capital);
		return mapObj;
	}
	
	public String getCapital(String CountryName) {
		Iterator<Map.Entry<String,String>> itr=mapObj.entrySet().iterator();
		while(itr.hasNext()) {
			Map.Entry<String,String> entry=itr.next();
			if(CountryName.equals(entry.getKey()))
				return mapObj.get(CountryName);
		}
		return "No Country Found";
	}
	
	public String getCountry(String capitalName) {
		Set<Entry<String, String>> set = mapObj.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while (itr.hasNext()) {
			Entry<String, String> e = itr.next();	
			if (e.getValue().equals(capitalName))
				return e.getKey();
		}
		return "No Capital Found";
	}
	
	public HashMap<String, String> swapKyeValue() {
		HashMap<String, String> mapObj2 = new HashMap<String, String>();
		Set<Entry<String, String>> set = mapObj.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while (itr.hasNext()) {
			Entry<String, String> e = itr.next();
			mapObj2.put(e.getValue(), e.getKey());
		}
		
		return mapObj2;
	}
	
	public ArrayList<String> toArrayList() {
		ArrayList<String> list = new ArrayList<>();
		
		Set<Entry<String, String>> set = mapObj.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while (itr.hasNext()) {
			Entry<String, String> e = itr.next();
			list.add(e.getKey());
		}
		return list;
	}
	public ArrayList<String> toArrayList2() {
		ArrayList<String> list = new ArrayList<>();
		
		Set<Entry<String, String>> set = mapObj.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while (itr.hasNext()) {
			Entry<String, String> e = itr.next();
			list.add(e.getValue());
		}
		return list;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Assignment1 c = new Assignment1();

		c.saveCountryCapital("India", "Delhi");
		c.saveCountryCapital("Japan", "Tokyo");
		c.saveCountryCapital("USA", "Washington D.C.");
		
		System.out.println(c.getCapital("India"));
		System.out.println(c.getCountry("Tokyo"));
		HashMap<String, String> mapObj2 = c.swapKyeValue();
		System.out.println(mapObj2);
		System.out.println(c.toArrayList());
		System.out.println(c.toArrayList2());
		
	}

}