package Exception_Handling;

import java.util.*;
public class Assignment2 {
	public static void main(String args[])throws Exception
	{
		int[] arr=new int[args.length];
		if(args.length==5)
		{
			int sum=0;
			float avg=0;
			try
		    {
			for(int i=0;i<args.length;i++)
			{
				arr[i]=Integer.parseInt(args[i]);
			}
			for(int i=0;i<args.length;i++)
			{
				sum=sum+arr[i];
			}
			avg=(float)sum/args.length;
			System.out.println("sum is: " + sum);
			System.out.println("average is: " + avg);
		    }
			
			catch (NumberFormatException ne) {
				System.out.println("NumberFormatException"+ne);
			} catch (ArithmeticException ae) {
				System.out.println("ArithmeticException"+ae);
			} catch (InputMismatchException ie) {
				System.out.println("InputMismatchException"+ie);
			}
			
			
		}
	}

}

