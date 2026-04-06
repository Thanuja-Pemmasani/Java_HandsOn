package String_StringBuffer;

import java.util.Scanner;

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter a string:");
     String str=sc.next();
     StringBuffer buffer=new StringBuffer(str);
     buffer.reverse();
     String data=buffer.toString();
     if(str.equals(data)) {
    	 System.out.println("String is a palindrome");
     }
     else
    	 System.out.println("String is not palindrome");
     
	}

}
/*OUTPUT

If you take input as a string "madam" then output will be

Enter a string:
madam
String is a palindrome

If you take input as a string "man" then output will be

Enter a string:
man
String is not palindrome


*/

