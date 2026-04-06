package Overriding_Polymorphism;

class Fruit {
    String name;
    String taste;
    int size;
    public void eat() {
    	System.out.println("Eating fruits");
    }
}
class Apple extends Fruit{
	Apple(){
		name="apple";
		taste="sweet";
	}
	public void eat() {
		System.out.println("The taste of the "+name+" is "+taste);
	}
}
class Orange extends Fruit{
	Orange(){
		name="orange";
		taste="sour";
	}
	public void eat() {
		System.out.println("The taste of the "+name+" is "+taste);
	}
class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Fruit f=new Fruit();
		   Apple a=new Apple();
		   Orange o=new Orange();
		   f.eat();
		   a.eat();
		   o.eat();
	}
   }
}