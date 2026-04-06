package String_StringBuffer;

import java.util.Scanner;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		    Scanner sc=new Scanner(System.in);
			System.out.println("Enter the first string:");
	        String str1=sc.next();
			System.out.println("Enter the second string:");
	        String str2=sc.next();
			int len=str1.length();
			if(str1.charAt(len-1)==str2.charAt(0))
			{
				System.out.println((str1.substring(0,len)+str2.substring(1)).toLowerCase());
			}
			else
			{
				System.out.println((str1+str2).toLowerCase());
			}
}
}
 

/*

Ex1)If you take input as given below,
Enter string1:
Sachin
Enter string2:
Tendulkar
sachin tendulkar  //output will be like this

Ex2)
Enter string1:
Mark
Enter string2:
Kate
markate   //output will be like this


*/