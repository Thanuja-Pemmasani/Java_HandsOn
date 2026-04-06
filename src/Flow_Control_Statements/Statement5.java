package Flow_Control_Statements;

public class Statement5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      char ch='P';
      if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z'))
      {
    	  System.out.println("Alphabet");
      }
      else if(ch>='0'&&ch<='9')
      {
    	  System.out.println("Digit");
      }
      else
    	  System.out.println("Special character");
	}

}
/* OUTPUT
 if you initialize a character as 'P' then output will be
 Alphabet
 
 if you initialize a character as '8' then output will be
 Digit

 if you initialize a character as '@' then output will be
 Special Character

 */
  