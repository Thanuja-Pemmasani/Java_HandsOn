package Collections.Map;

import java.util.TreeMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

class ContactList {
	TreeMap<String,Integer> contacts = new TreeMap<>();
	
	public void addContact(String name, Integer number) {
		contacts.put(name, number);
	}
	
	public void removeContact(String name) {
		contacts.remove(name);
	}
	public String getContactName(Integer number) {
		Set<Entry<String,Integer>> set = contacts.entrySet();
		Iterator<Entry<String,Integer>> itr = set.iterator();
		
		while (itr.hasNext()) {
			Entry<String,Integer> e = itr.next();	
			if (e.getValue().intValue()==number)
				return e.getKey();
		}
		return "No Name Found";
	}
	
	public Integer getContactNumber(String name) {
		Iterator<Map.Entry<String,Integer>> itr=contacts.entrySet().iterator();
		while(itr.hasNext()) {
			Map.Entry<String,Integer> entry=itr.next();
			if(name.equals(entry.getKey()))
				return contacts.get(name);
		}
		return null;
	}
	
	public void listAllContacts() {
		Set<Entry<String, Integer>> set = contacts.entrySet();
		Iterator<Entry<String, Integer>> it = set.iterator();
		
		while (it.hasNext()) {
			Entry<String, Integer> e = it.next();
			System.out.println(e);
		}
	}
}

public class Assignment2 {

public static void main(String[] args) {
		// TODO Auto-generated method stub
		ContactList contactsList = new ContactList();
		
		contactsList.addContact("Ajay", 98310983);
		contactsList.addContact("Police", 100);
		contactsList.addContact("Vijay", 98765432);
				
		System.out.println("Police: " + contactsList.getContactNumber("Police"));
		System.out.println("98765432: " + contactsList.getContactName(98765432));
		
		System.out.println();
		contactsList.listAllContacts();
	}

}