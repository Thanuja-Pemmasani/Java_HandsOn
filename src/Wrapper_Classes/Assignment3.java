package Wrapper_Classes;

import java.util.Scanner;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the integer number (1 to 255) :");
		int intNum = sc.nextInt();
		
		String output = String.format("%8s", Integer.toBinaryString(intNum)).replace(' ', '0');
		System.out.println(output);	
	}
}
/*Output for above program will be
EX1)
Enter the integer number (1 to 255) :16
00010000

EX2)
Enter the integer number (1 to 255) :100
01100100

*/