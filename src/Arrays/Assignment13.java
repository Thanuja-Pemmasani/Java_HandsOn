package Arrays;

public class Assignment13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 if (args.length != 4) {
	      System.out.println("Please enter 4 integer numbers");
	      System.exit(1);
	  }
	  int[][] arr = {{Integer.parseInt(args[0]), 
    	              Integer.parseInt(args[1])},
                     {Integer.parseInt(args[2]),
    	            Integer.parseInt(args[3])}};
      System.out.println("The given array is : ");
      for (int i = 0; i < 2; i++) {
          for (int j = 0; j < 2; j++) {
              System.out.print(arr[i][j] + " ");
          }
          System.out.println("");
      }
      System.out.println("The reverse of the array is : ");
      for (int i = 1; i >= 0; i--) {
          for (int j = 1; j >= 0; j--) {
              System.out.print(arr[i][j] + " ");
       }
        System.out.println("");
	}
   }
}

/*OUTPUT
  
Ex1)If you give inputs as 1 2 3 in command line arguments then output will be

    Please enter 4 integer numbers
  
Ex2)If you give input as 1,2,3,4 in command line arguments then output will be

The given array is : 
1 2 
3 4 

The reverse of the array is : 
4 3 
2 1 

*/