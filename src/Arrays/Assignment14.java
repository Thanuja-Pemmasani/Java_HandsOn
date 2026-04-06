package Arrays;

import java.util.Arrays;

public class Assignment14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 if (args.length != 9) {
	            System.out.println("Please enter 9 integer numbers");
	            System.exit(1);
	        }
	        int[][] arr = {{Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2])},
	                       {Integer.parseInt(args[3]), Integer.parseInt(args[4]), Integer.parseInt(args[5])},
	                       {Integer.parseInt(args[6]), Integer.parseInt(args[7]), Integer.parseInt(args[8])}};
	        int[]numbers= Arrays.stream(args).mapToInt(Integer::parseInt).toArray();
	        Arrays.sort(numbers);
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++)
	                System.out.print(arr[i][j] + " ");
	            System.out.println("");
	        }
	        System.out.println("The biggest number in the given array is " + numbers[numbers.length - 1]);
	}

}
/*OUTPUT

Ex1)If you give inputs as 1 2 3 4 5 6 in command line arguments then output will be

    Please enter 9 integer numbers
    
Ex2)If you give inputs as 1 23 45 55 121 222 56 77 89 in command line arguments then output will be
    
    1 23 45 
    55 121 222 
    56 77 89 
    
    The biggest number in the given array is 222

*/
