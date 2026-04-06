package Interfaces.live;
import Interfaces.music.string.Veena;
import Interfaces.music.wind.Saxophone;

public class Test {
	public static void main(String[] args)
	{
		Veena v=new Veena();
		Saxophone s=new Saxophone();
		
		v.play();
		s.play();
	}
}
