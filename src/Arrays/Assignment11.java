package Arrays;
import java.util.Scanner;
public class Assignment11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter no.of elements:");
     int n=sc.nextInt();
     int arr[]=new int[n];
     int flag=0;
     System.out.println("Enter the array elements:");
     for(int i=0;i<n;i++) {
    	 arr[i]=sc.nextInt();
     }
     for(int i:arr) {
    	 if(i==1||i==4) {
    		 continue;
    	 }
    	 else {
    		 flag=1;
    	 }
     }
     if(flag==0) {
    	 System.out.println("true");
     }
     else
    	 System.out.println("false");
	}
}

/*OUTPUT
 
If you give array elements as [1,4,1,4] then output will be 'true'

If you give array elements as [1,4,2,4] then output will be 'false'

If you give array elements as [1,1] then output will be 'true'

*/