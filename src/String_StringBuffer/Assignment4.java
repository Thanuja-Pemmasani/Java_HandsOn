package String_StringBuffer;

import java.util.Scanner;

public class Assignment4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
        String next="";
        System.out.println("Enter the string:");       
        String a= sc.nextLine();
        int len=a.length();
        if(len%2==0){
            next=a;
            System.out.println(next.substring(0,len/2));
           
        }
        else
        {
        System.out.print("null");
	}
  }
}
	
/*
Ex1)
Enter the string
i/p:TomCat
o/p:Tom

Ex2)
Enter the string
i/p:Apron
o/p:null
*/