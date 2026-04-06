package String_StringBuffer;

import java.util.Scanner;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        String next="";
        System.out.println("Enter the string:");
        String x=sc.nextLine();
        int len=x.length();
        if(len<=1) {
        	next=x;
        }
        else {
        	for(int i=0;i<len;i++) {
        		next=next+x.charAt(0)+x.charAt(1);
        	}
        }
        System.out.println(next);
        sc.close();
	}

}

/*
Ex1)If you take input as wipro,then output will be
Enter the string:
Wipro
WiWiWiWiWi

*/