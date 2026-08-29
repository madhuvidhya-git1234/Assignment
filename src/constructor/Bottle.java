package constructor;

public class Bottle {
	//non static variable
	 String color;
	 int price;
	 int size;
	//no arguments constructors
	public Bottle(){
		System.out.println("Bottle details");
	}
	//parameterized constructors
	public Bottle(int a ,String d) {
	    price=a;
	    color=d;
	}
	public Bottle(int a ,String d,int c) {
	    price=a;
	    color=d;
	    size=c;
	}
	}


	 class BottleDriver {
		  public static void main(String[] args){
			  Bottle b=new Bottle(200,"RED");
			  b.color="red";
			  b.price=567;
			//  b.size=7;
			  System.out.println("color:"+b.color);
			  System.out.println("price:"+b.price);
			  System.out.println("price:"+b.size);
			
			  }
}
