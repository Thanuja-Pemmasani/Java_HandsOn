package String_StringBuffer;

import java.util.Scanner;

public class Assignment5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a string:");
       String x=sc.nextLine();
       int len=x.length();
       System.out.println(x.substring(1,len-1));
	}

}


/*
 
Ex1)
Enter a string:
i/p:Suman
o/p:uma

*/