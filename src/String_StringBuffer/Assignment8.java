package String_StringBuffer;

import java.util.Scanner;

public class Assignment8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
        String s=sc.next();
		int n=s.length();
		int count=0;
		for(int i=0;i<n;i++)
		{
			if(s.charAt(i)=='*')
			{
				count=i;
			}
		}
		System.out.println(s.substring(0, count-1)+s.substring(count+2, n));
	}

}


/*

Ex1)Enter the string:
    i/p:ab*cd
    o/p:ad

*/