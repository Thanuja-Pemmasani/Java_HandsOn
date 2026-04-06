package Arrays;

import java.util.Scanner;

public class Assignment10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no.of elements:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter array elements");
		int j=-1,temp;
		for(int i=0;i<n;i++)
		{
		  arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
		   if(arr[i]%2==0)
	      {
		   j++;
		   temp=arr[i];
		   arr[i]=arr[j];
		   arr[j]=temp;
		  }
		}
		for(int i:arr)
		{
		  System.out.print(i+" ");
		}
	}

}

/*OUTPUT
 If you take input as [1,0,1,0,0,1,1] then output will be [0,0,0,1,1,1,1]
 
 If you take input as [3,3,2] then output will be [2,3,3]
 
 If you take input as [2,2,2] then output will be [2,2,2]
 
 */
