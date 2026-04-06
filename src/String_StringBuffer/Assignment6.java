package String_StringBuffer;

import java.util.Scanner;

public class Assignment6 {

	static String shortLongShort(String str1, String str2) {
		if(str1.length() < str2.length())
			return str1 + str2 + str1;
		else
			return str2 + str1 + str2;
	}
	
   public static void main(String[] args) {
	// TODO Auto-generated method stub
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter the 1st string: ");
	String x = sc.nextLine();
	System.out.print("Enter the 2nd string: ");
	String y = sc.nextLine();
	
	System.out.println(shortLongShort(x, y));
	
     }
 }
/*
Ex)i/p: Enter the 1st string: hello
        Enter the 2nd string: hi
   0/p: hihellohi

  
 */

