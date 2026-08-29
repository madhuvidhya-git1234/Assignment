package has_a_relationagrigation;
public class Sim {
	String color;
	int simno;
	//  creating the parametarized constructor
	Sim( String color,int simno){
	this.color=color;
	this.simno=simno;
	}
	// show the  method
	public void simDetails() {
		System.out.println(" I am from sim");
		System.out.println(" the color is:"+color);  
		System.out.println(" the simno is:"+simno );
	}
}
	// creating the another class
	class Mobiles{
		String brand;
		String color; 
		Sim s;
		//constructor
		Mobiles( String brand,String color){
		this.brand=brand;
		this.color=color;
		}
		// show  the method
		public void  mobileDetails() {
	   System.out.println( " the brand is:"+brand );
		System.out.println( "the color is: " +color);
	}
 public void insertSim(String color,int simno ) {
	  s=new Sim(color,simno);
	 System.out.println( " sim inserted was successfully");
	 
 }
 public void removeSim() {
	 s=null;
	 System.out.println( "  sim removed was succsefully");
 }
	 
 }
	
