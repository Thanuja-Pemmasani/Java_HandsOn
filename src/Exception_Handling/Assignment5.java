package Exception_Handling;

import java.util.*;
class AgeErrorException extends Exception
{
	public AgeErrorException()
	{
		System.out.println("Enter only the valid age.");
	}
}

public class Assignment5 {
public static void main(String args[])
{
	String name="";
    int age;
    try
    {
    	name=args[0];
    	age=Integer.parseInt(args[1]);
    	if(age>=18 && age<60)
    	{
    		System.out.println("name and age are accepted.");
    	    System.out.println("name:"+name+","+"age:"+age);
    	}
    	else
    	{
    		throw new  AgeErrorException();
    	}
    	 
    }
    catch(AgeErrorException ae)
    {
    	System.out.println(ae);
    }
  }
}