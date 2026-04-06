package Arrays;
import java.util.Arrays;
public class Assignment12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array1 = {1,2,3};
		int[] array2 = {4,5,6};
		System.out.println("Array1: "+Arrays.toString(array1)); 
		System.out.println("Array2: "+Arrays.toString(array2)); 
	    int[] array_new = {array1[1], array2[1]};	
		System.out.println("New Array: "+Arrays.toString(array_new));

	}

}

/*OUTPUT 

If you give input as {[1,2,3],[4,5,6]} then output will be [2,5]

If you give input as {[7,7,7],[3,8,0]} then output will be [7,8]

If you give input as {[5,2,9],[1,4,5]} then output will be [2,4]

*/