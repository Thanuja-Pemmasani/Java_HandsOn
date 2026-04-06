package Arrays;

public class Assignment8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int[]arr= {10,3,6,1,2,7,9};
      int sum=0;
      int flag=0;
      for(int i=0;i<arr.length;i++) {
    	  if(arr[i]==6) {
    		  flag=1;
    	  }else if(arr[i]==7){
    		  flag=0;
    		  i++;
    	  }
    	  if(flag!=1) {
    		  sum=sum+arr[i];
    	  }
      }
      System.out.println(sum);
	}

}
/*OUTPUT
Eg1) Array Elements - 10,3,6,1,2,7,9
O/P: 22   
[i.e 10+3+9]

Eg2) Array Elements - 7,1,2,3,6
O/P:19

Eg3) Array Elements - 1,6,4,7,9
O/P:10

*/