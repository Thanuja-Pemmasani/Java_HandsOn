package Loop_Statements;
import java.util.Scanner;
public class Loop6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	      int i,j, n;
	      Scanner sc= new Scanner(System.in);
	      System.out.println("Please enter an integer number");
	      n = sc.nextInt();
	      System.out.println("Floyd's triangle :-");
	      for(i=1;i<=n;i++)
	      {
	         for(j=1;j<=i;j++)
	           {
	             System.out.print("* ");  
	           }
	          System.out.println();
	      }
	}

}