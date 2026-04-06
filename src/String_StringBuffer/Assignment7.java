package String_StringBuffer;

import java.util.Scanner;

public class Assignment7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
        System.out.println("Enter the string:");       
        String s= sc.nextLine();
        int len=s.length();
        if((s.charAt(0)=='x') && (s.charAt(len-1)=='x'))
        {
         System.out.println(s.substring(1,len-1));
        }
        else
        {
          System.out.println(s);
        }
	}
}

/*

Ex1)Enter the string:
i/p:xHix
o/p:Hi

Ex2)Enter the string:
i/p:America
o/p:America

*/