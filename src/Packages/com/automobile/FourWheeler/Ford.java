package Packages.com.automobile.FourWheeler;

public class Ford {
	public String modelname,registernumber,ownername;
	int speed;
	public Ford(String modelname,String registernumber,String ownername)
	{
		this.modelname=modelname;
		this.registernumber=registernumber;
		this.ownername=ownername;
	}
		public String getModelName() {
			// TODO Auto-generated method stub
			System.out.println("Ford ModelName:"+modelname);
			return null;
		}

		public String getRegistrationNumber() {
			// TODO Auto-generated method stub
			System.out.println("Ford RegisterNumber:"+registernumber);
			return null;
		}

		public String getOwnerName() {
			// TODO Auto-generated method stub
			System.out.println("Ford OwnerName:"+ownername);
			return null;
		}
		public int speed(int speed)
		{
			System.out.println("Speed of the vehicle:"+speed);
			return 0;
			
		}
	   public void tempControl()
	   {
		   System.out.println("Provides facility to control the air conditioning device which is available in the car.");
	   }
}
