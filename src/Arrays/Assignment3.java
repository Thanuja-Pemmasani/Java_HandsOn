package Arrays;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array={1,4,34,56,7};
		int  key=56;
		int i, flag=0;
		for(i = 0; i < array.length; i++) 
		{
			if(array[i] == key) 
			{
				flag=1;
				System.out.println(i);
				break;
			}
		}
		if(flag==0) 
		{
			System.out.println("-1");
		}
	}
}
/*OUTPUT FOR THE ABOVE PROGRAM WILL BE
 
 If you give key value as 90 then output will be '-1'
 
 If you give key value as 30 then output will be '2' because 2 is the index value of 25
 
 
 */
