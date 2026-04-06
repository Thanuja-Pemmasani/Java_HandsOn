package Flow_Control_Statements;

public class Statement2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int number=Integer.parseInt(args[0]);
       if(number%2==0)
    	   System.out.println(number+" is even");
       else
    	   System.out.println(number+" is odd");
	}
}
/*OUTPUT
 We have to give input in commandline arguments,if you give 8 as input then output will be
 8 is even

 If you give 3 as input in commandline arguments then output will be
 3 is odd

*/