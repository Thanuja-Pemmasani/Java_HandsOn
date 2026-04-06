package Flow_Control_Statements;
import java.util.Scanner;
public class Statement1a {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int number=sc.nextInt();
		if(number>0) {
			System.out.println(number+" is Positive");
		}
		else if(number<0) {
			System.out.println(number+" is Negative");
		}
		else
			System.out.println(number+" is Zero");

	}

}
