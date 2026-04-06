package Arrays;
import java.util.Scanner;
public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of an array :");
		int n=sc.nextInt();
		int array[]=new int[n];
		System.out.println("Enter Array Elements:");
		for(int i=0;i<n;i++)
		{
		   array[i]=sc.nextInt();										
		}
		int sum=0;
		for(int i=0;i<n;i++) {
			sum = sum + array[i];
		}
		System.out.println("The sum of the array is: "+sum);
		double average = (sum/n);											
		System.out.println("The average of the array is: "+average);	
	}

}
