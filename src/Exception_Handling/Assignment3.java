package Exception_Handling;

import java.util.*;
 
public class Assignment3{
	public static void main(String args[])
	{
		Scanner ob=new Scanner(System.in);
		try
		{
			for(int i=0;i<2;i++)
			{
				String name="";
				int sub1=0;
				int sub2=0;
				int sub3=0;
				name=ob.next();
				if(ob.hasNextInt())
					sub1=ob.nextInt();
				else
					throw new NumberFormatException();
				if(ob.hasNextInt())
					sub2=ob.nextInt();
				else
					throw new NumberFormatException();
				if(ob.hasNextInt())
					sub3=ob.nextInt();
				else
					throw new NumberFormatException();
				if(sub1<0)
					throw new NegativeValuesException();
				if(sub1>100) throw new ValuesOutOfRangeException();
				if(sub2<0)
					throw new NegativeValuesException();
				if(sub2>100) throw new ValuesOutOfRangeException();
				if(sub3<0)
					throw new NegativeValuesException();
				if(sub3>100) throw new ValuesOutOfRangeException();
				System.out.println(name);
				System.out.println("sub1 is="+sub1);
				System.out.println("sub2 is="+sub2);
				System.out.println("sub3 is="+sub3);
				
			}
			
		}
		catch(NegativeValuesException e)
		{
			System.out.println(e.getMessage());
		}
		catch(ValuesOutOfRangeException e)
		{
			System.out.println(e.getMessage());
		}
		
	}

}
class NegativeValuesException extends Exception
{
	 public NegativeValuesException()
	 {
		 System.out.println("Enter only positive values.");
	 }
}
class ValuesOutOfRangeException extends Exception
{
	 public ValuesOutOfRangeException()
	 {
		 System.out.println("Enter only integer values within 0-100.");
	 }
}

