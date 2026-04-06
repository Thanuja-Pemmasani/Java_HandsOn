package Arrays;

import java.util.Arrays;

public class Assignment7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr={12,34,12,45,67,89};
		//System.out.println("Array with duplicate elements:"+ Arrays.toString(arr));
		Arrays.sort(arr);       
		int temp=arr[0];      
		//System.out.print("Array elements after removing duplicates:");
		System.out.print(temp);  
		for(int i=1;i<arr.length;i++)      
		{           
			if(temp!=arr[i]) 
				System.out.print(" "+arr[i]);           
			temp=arr[i];      
			} 
		}
	}


/*OUTPUT OF THE ABOVE PROGRAM WILL BE:

OUTPUT:12 34 45 67 89

*/