package Loop_Statements;
import java.util.Scanner;
public class Loop5{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int num = sc.nextInt();
		int sum;
		for(sum = 0; num > 0; num = num/10) 
		{ 
	        sum=sum+(num%10);
		}
     	System.out.println(sum);
	}

}


/*OUTPUT

 If you give input number as 1234 then output will be 
 Enter the number:1234
 10

*/