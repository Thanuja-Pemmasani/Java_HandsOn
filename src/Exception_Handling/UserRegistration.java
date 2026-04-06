package Exception_Handling;

import java.util.*;
class InvalidCountryException extends Exception
{
	public InvalidCountryException()
	{
		System.out.println("Invalid Country Exception.");
		System.out.println("User outside india cannot be registered.");
	}
}


public class UserRegistration 
{
 public void registerUser(String usrname,String usrcountry) throws InvalidCountryException
 {
	 if(!usrcountry.equalsIgnoreCase("India")) 
		 throw new InvalidCountryException();
	 else
		 System.out.println("User registration done successfully");
 }
 public static void main(String args[]){
	 Scanner ob=new Scanner(System.in);
	 String name="",countryname="";
	 System.out.println("Enter the user name:");
	 name=ob.nextLine();
	 System.out.println("Enter country name of the user:");
	 countryname=ob.nextLine();
	 UserRegistration ur=new UserRegistration();
	 try
	 {
		 ur.registerUser(name,countryname);
     }
	 catch(InvalidCountryException e)
	 {

	 }
   }
}

/*OUTPUT
 
EX1)
Enter the user name:
Mickey
Enter country name of the user:
us
Invalid Country Exception.
User outside india cannot be registered.

EX2)
Enter the user name:
Mini
Enter country name of the user:
India
User registration done successfully

*/
