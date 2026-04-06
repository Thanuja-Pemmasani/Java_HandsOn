package Loop_Statements;
import java.util.Scanner;
public class Loop7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number :");
		int num = sc.nextInt();
		int digit, reverse = 0;
		
		while(num>0) {
			digit = num%10;
			reverse = reverse*10+digit;
			num = num/10;
		}
		System.out.println(reverse);
	}

}

/*OUTPUT

 If you give input as 1234 then output will be
 
 Enter the number:1234
 4321

 Enter the number:1004
 4001

*/