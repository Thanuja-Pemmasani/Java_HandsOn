package Flow_Control_Statements;

public class Statement3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		if(args.length==0) {
			System.out.println("no values");
		}
		else
			for(int i=0;i<args.length;i++) {
				System.out.print(args[i]);
				if(i<args.length-1)
					System.out.print(",");
			}			 
	}
}
/*OUTPUT
  //if program has not received command line arguments then output will be
  No values
  
  //if program has received command line arguments then output will be
  Mumbai,Bangalore
 */
 
