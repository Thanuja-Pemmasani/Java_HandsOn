package Arrays;
import java.util.Scanner;
public class Assignment5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the length of array elements:");
      int n=sc.nextInt();
      int array[]=new int[100];
      System.out.println("Enter array elements:");
      for(int i=0;i<n;i++) {
    	array[i]=sc.nextInt();
      }
      for(int i=0;i<n-1;i++){
    	  for(int j=0;j<n-1;j++){
    		  if(array[j] > array[j+1]) {
    			  int temp=array[j+1];
    			  array[j+1]=array[j];
    			  array[j]=temp;
    		  }
    	  }
      }
      System.out.println("Largest two numbers in the given array are:"+array[n-1]+","+array[n-2]);
	  System.out.println("Smallest two numbers in the given array are:"+array[0]+","+array[1]);
	}

}
/*OUTPUT

If you take input as given below

Enter the length of array elements:
5

Enter array elements:
10 20 4 69 3 

Largest two numbers in the given array are:69,20
Smallest two numbers in the given array are:3,4

*/
