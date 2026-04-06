package Loop_Statements;
import java.util.Scanner;
public class Loop8{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int temp, num, digit, reverse = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		num = sc.nextInt();
		temp = num;
		while(temp > 0) {
			digit = temp % 10;
			reverse = reverse * 10 + digit;
			temp = temp / 10;
		}
		
		if(num == reverse) {
			System.out.println(num + " "+ "is a palindrome");
		}
		else {
			System.out.println(num + " "+ "is not a palindrome");
		}
	}

}
/*OUTPUT
 If you give input as '110011' then output will be
 110011 is a palindrome
 
 If you give input as '1234' then output will be
 1234 is not a palindrome
 
 */
