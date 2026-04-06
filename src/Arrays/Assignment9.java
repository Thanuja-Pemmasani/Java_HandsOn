package Arrays;
import java.util.Scanner;
public class Assignment9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		int copy[]=new int[n];
		System.out.println("Enter array elements:");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		int k=0;
		for(int j=0;j<n;j++)
		{
			if(arr[j]==10)
			{
				continue;
			}
			else
			{
				copy[k++]=arr[j];
			}
		}
		for(int x=0;x<n;x++)
		{
			System.out.print(copy[x]+" ");
		}
	}

}


/*OUTPUT 
 
If you take input numbers as [1,10,10,2] then output will be [1,2,0,0]

If you take input numbers as [10,2,10] then output will be [2,0,0]

If you take input numbers as [1,99,10] then output will be [1,99,0]

*/