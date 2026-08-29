package opps;
public class Car {
		 //properties
		 int price;
		 String brand;
		 int size;
		 //creating getter
		 public int getprice() {
			 return price;
		 }
		 public String getbrand() {
			 return brand;
		 }
		 public int getsize() {
			 return size;
		 
		//crating setter
		 public void setprice( int price) {
			 this.price=price; 
		 }
		 public void setbrand( String brand) {
			 this.brand=brand;
		 }
		 public void setsize( int size) {
			 this.size=size;
		 }
	 class  driverCar{ 
			public static void main (String []args) {
			Car c=new Car();
			System.out.println( c.getprice());
			System.out.println( c.getbrand());
			System.out.println( c.getsize());
			c.setprice(12000);
			System.out.println( "The price is:"+ c.getprice());
			c.setbrand("acear");
			System.out.println( "The is brand:"+ c.getbrand());
			c.setsize(100);
			System.out.println( "The is size:"+ c.getsize());

		
		
		}
}
}