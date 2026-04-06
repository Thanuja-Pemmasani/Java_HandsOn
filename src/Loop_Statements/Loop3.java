package Loop_Statements;
import java.util.Scanner;
public class Loop3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num, i, count=0;
	      Scanner sc = new Scanner(System.in);
	      System.out.print("Enter a Number: ");
	      num = sc.nextInt();
	      for(i=2; i<num/2; i++)
	      {
	         if(num%i == 0)
	         {
	            count++;
	            break;
	         }
	      }
	      if(count==0)
	         System.out.println(num+" is a Prime Number");
	      else
	         System.out.println(num+" is not a Prime Number");
	}

}
/*OUTPUT
 If you give input as 12 then the output will be
 12 is not a Prime Number
 
 If you give input as 13 then the output will be
 13 is a Prime Number
 
 */
