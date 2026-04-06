package Flow_Control_Statements;

public class Statement6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = Integer.parseInt(args[0]);
		String gender = args[1];
		/* enter the age in between the range of 1-100 and enter the gender as Male or Female */
		if(gender.equals("Female") && age>=1 && age<=58){
			System.out.println("Interest is 8.2%");
		}
		else if(gender.equals("Female") && age>=59 && age<=100) {
			System.out.println("Interest is 9.2%");
		}
		else if(gender.equals("Male") && age>=1 && age<=58) {
			System.out.println("Interest is 8.4%");
		}
		else if(gender.equals("Male") && age>=59 && age<=100) {
			System.out.println("Interest is 10.5%");
		}
		else {
			System.out.println("Please enter correct gender and age");
		}
	  }

}
/* OUTPUT

 if you enter 20 and Female as input in commandline arguments it will display the output as
 Interest is 8.2%
 
 if you enter 80 and Female as input in commandline arguments it will display the output as
 Interest is 9.2%
 
 if you enter 30 and Male as input in commandline arguments it will display the output as
 Interest is 8.4%
 
 if you enter 89 and Male as input in commandline arguments it will display the output as
 Interest is 10.5%
 
 if you enter 0 and Male as input in commandline arguments it will display the output as
 please enter correct gender and age
 
 if you enter 0 and Female as input in commandline arguments it will display the output as
 please enter correct gender and age
 
 */
