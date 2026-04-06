package String_StringBuffer;

import java.util.Scanner;

public class Assignment10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner in = new Scanner(System.in);
	      System.out.println("Enter the string:");
	      String sc= in.nextLine();
	      System.out.println("Enter the number of repetitions:");
	      int n = in.nextInt();
	      int len=sc.length();
          String res="";
	      for(int i=0;i<n;i++)
          {
           res=res+sc.substring(len-n,len);
          }
	     System.out.println(res);
	}

}
/*
 
Ex1)
i/p: Enter the string:
     Wipro
     Enter the number of repetitions:3
 o/p:propropro
 
 */
