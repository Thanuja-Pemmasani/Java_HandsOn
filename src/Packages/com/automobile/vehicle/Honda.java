package Packages.com.automobile.vehicle;

public class Honda {
	public String modelname,registernumber,ownername;
    int speed;
	public Honda(String modelname,String registernumber,String ownername)
	{
		this.modelname=modelname;
		this.registernumber=registernumber;
		this.ownername=ownername;
	}

	public String getModelName() {
		// TODO Auto-generated method stub
		System.out.println("Honda ModelName:"+modelname);
		return null;
	}

	public String getRegistrationNumber() {
		// TODO Auto-generated method stub
		System.out.println("Honda RegistrationNumber:"+registernumber);
		return null;
	}

	public String getOwnerName() {
		// TODO Auto-generated method stub
		System.out.println("Honda OwnerName:"+ownername);
		return null;
	}
	public int getSpeed(int speed)
	{
		this.speed=speed;
		System.out.println("speed of vehicle:"+speed);
		return 0;
	}
	public void cdPlayer()
	{
		System.out.println("controls cd player");
	}

}
