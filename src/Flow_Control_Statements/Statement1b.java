package Flow_Control_Statements;
public class Statement1b {
public  static void main(String[] args) {
	//TODO Auto-generated method stub
	int a=Integer.parseInt(args[0]);
	int b=Integer.parseInt(args[1]);
	int digit1=a%10;
	int digit2=b%10;
	if(digit1==digit2) {
		System.out.println(true);
	}
	else
		System.out.println(false);
    }
}

/*OUTPUT
  We have to give input i.e 27 and 57 in commandline arguments then output will be
  true

  If you give input as7,17 in commandline arguments then output will be
  true

  If you give input as 6,17 in commandline arguments then output will be
  false
  
  If you give input as 3,113 in commandline arguments then output will be
  true

*/