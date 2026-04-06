package Wrapper_Classes;

public class Test {

	public static void main(String[] args)
	{
		int number = Integer.valueOf(args[0]);
		System.out.println("Given Number : "+number);
		System.out.println("Binary equivalent :"+Integer.toBinaryString(number));
		System.out.println("Binary equivalent :"+Integer.toOctalString(number));
		System.out.println("Binary equivalent :"+Integer.toHexString(number));
		
	}
}

/*Output for above program will be
  
Given Number : 20
Binary equivalent :10100
Binary equivalent :24
Binary equivalent :14

*/