package Flow_Control_Statements;
import java.util.Scanner;
public class Statement7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a character");
		char var = sc.next().charAt(0);
		if (var >= 'a' && var <= 'z')
			System.out.println((char)(var-32));	//lowercase to uppercase
	     else
	    	 System.out.println((char)(var+32)); //uppercase to lowercase
	}

}
/*OUTPUT
 If you enter input as 'a' then output will be
 A
 
 If you enter input as 'A' then output will be
 a
 */
