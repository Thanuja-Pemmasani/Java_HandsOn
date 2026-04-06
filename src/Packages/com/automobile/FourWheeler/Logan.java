package Packages.com.automobile.FourWheeler;

public class Logan {
	public String modelname,registernumber,ownername;
	int speed;
	public Logan(String modelname,String registernumber,String ownername)
	{
		this.modelname=modelname;
		this.registernumber=registernumber;
		this.ownername=ownername;
	}
		public String getModelName() {
			// TODO Auto-generated method stub
			System.out.println("Logan ModelName:"+modelname);
			return null;
		}

		public String getRegistrationNumber() {
			// TODO Auto-generated method stub
			System.out.println("Logan RegisterNumber:"+registernumber);
			return null;
		}

	
		public String getOwnerName() {
			// TODO Auto-generated method stub
			System.out.println("Logan OwnerName:"+ownername);
			return null;
		}
		public int speed(int speed)
		{
			System.out.println("Speed of the vehicle:"+speed);
			return 0;
			
		}
	   public void gps()
	   {
		   System.out.println("Provides facility to control gps.");
	   }
}
