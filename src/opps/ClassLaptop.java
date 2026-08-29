package opps;
public class ClassLaptop {
	//create non static variable
  String brand;
  String model;
  String RAM;
  String storage;
  int price;
  String procceser;
  //create two static variable
  static String operatingsyatem ;
  static int laptopcount;
  //costructor overloading  and
	   //constuctor chaining
	    public ClassLaptop(String brand) {
		  this.brand=brand; 
	}
	    public ClassLaptop(String brand,String model) {
	    	this(brand);
	    	this.model=model;
	    }
	    //non static method
	    public void Laptopdetail() {
	    	System.out.println("brand name is:"+brand);
	    	System.out.println("model is:"+model);
	    	System.out.println("RAM is:"+RAM);
	    	System.out.println("storage is:"+storage);
	    	System.out.println("price is:"+price);
	    	System.out.println("procceser is:"+procceser);
	    }
	    //static method
	    public static void Laptopdetails() {
	    	System.out.println( " operatingsystem is linux");
	    	System.out.println(" laptop count 43");
	    }
   }

