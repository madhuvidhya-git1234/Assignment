package has_a_relation;
//depent class
public class Battery {
String color;
int capacity;
//creating  parametarized constructor
    Battery(String color,int capacity){
      this.color=color;
       this.capacity=capacity;
    }
public void batterydetails(){
	System.out.println( "I am Battery");
	System.out.println( "The color is:"+ color );
	System.out.println( "tha capacity is :" +capacity);
}
}
//create container class
class Mobile{
	String brand;
	String color;
	int price;
	Battery bat;

// parametarized intialization
      Mobile(String brand, String color,int price,Battery bat){
    	 this.brand=brand;
    	 this.color=color;
    	 this.price=price;
    	 this.bat=bat; 
      }
     
public void mobiledetails() {
	System.out.println("I am mobile");
	System.out.println("The brand is:" +brand );
	System.out.println( "The color is:"+color);
     System.out.println("The  price is:"+price);
					
}
}


