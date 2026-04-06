package Packages.com.automobile.twowheeler;

import Packages.com.automobile.Vehicle;

public class Hero extends Vehicle {
	public String modelname,registernumber,ownername;
    int speed;
	public Hero(String modelname,String registernumber,String ownername)
	{
		this.modelname=modelname;
		this.registernumber=registernumber;
		this.ownername=ownername;
	}

	@Override
	public String getModelName() {
		// TODO Auto-generated method stub
		System.out.println("Hero ModelName:"+modelname);
		return null;
	}

	@Override
	public String getRegistrationNumber() {
		// TODO Auto-generated method stub
		System.out.println("Hero RegistrationNumber:"+registernumber);
		return null;
	}

	@Override
	public String getOwnerName() {
		// TODO Auto-generated method stub
		System.out.println("Hero OwnerName:"+ownername);
		return null;
	}
	public int getSpeed(int speed)
	{
		this.speed=speed;
		System.out.println("speed of vehicle:"+speed);
		return 0;
	}
	public void radio()
	{
		System.out.println("radio");
	}

}
