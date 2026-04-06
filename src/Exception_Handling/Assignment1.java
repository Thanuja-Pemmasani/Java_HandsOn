package Exception_Handling;

import java.util.*;

public class Assignment1 {

	public static void main(String[] args) {
		
		System.out.println("Enter number of elements in array:");
		Scanner sc=new Scanner(System.in);
		int arraySize=sc.nextInt();
		
		int[] elements=new int[arraySize];
		
		System.out.println("Enter elements in array:");
		
		for(int i=0;i<arraySize;i++)
		{
			elements[i]=sc.nextInt();
		}
		System.out.println("Enter the index of the array element you want to access:");
		
		int index=sc.nextInt();
		
		try
		{
			System.out.println("The array element at index "+index+" = "+elements[index]);
			System.out.println("The array element successfully accessed");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("java.lang.ArrayIndexOutOfBoundsException");
		}
		//sc.close();
	}
 }

/*OUTPUT
EX1)
Enter number of elements in array:
2
Enter elements in array:
50 80
Enter the index of the array element you want to access:
1
The array element at index 1 = 80
The array element successfully accessed

EX2)
Enter number of elements in array:
2
Enter elements in array:
50 80
Enter the index of the array element you want to access:
9
java.lang.ArrayIndexOutOfBoundsException


*/