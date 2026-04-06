package Arrays;
import java.util.Scanner;
public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the length of an array");
      int n=sc.nextInt();
      int []array=new int[n];
      System.out.println("Enter elements of an array");
      for(int i=0;i<n;i++) {
    	  array[i]=sc.nextInt();
      }
      int max=array[0];
      for(int i=1;i<n;i++) {
    	  if(array[i]>max) {
    		  max=array[i];
    	  }
      }
      System.out.println("The maximum value of an array is:"+max);
      int min =array[0];
      for(int i=1;i<n;i++) {
    	  if(array[i]<min) {
    		  min=array[i];
    	  }
      }
      System.out.println("The minimum value of an array is:"+min);	  
	}

}
