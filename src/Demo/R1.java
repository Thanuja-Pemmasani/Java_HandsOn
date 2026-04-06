package Demo;

public class R1 {
    public static void main(String[] args) {
		int i=5;
		boolean a1=true;
		boolean a2=false;
		if(i==4&&!a2) 
			System.out.print("1");
	    System.out.print("2");
		if((a2=true)&&a1)
			System.out.print("3");
	}
}
