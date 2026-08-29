package opps;
  class DriverLaptop {
public static void main (String[]args) {
	//object 1
	ClassLaptop s=new ClassLaptop( "hp");
	s.Laptopdetail();
	s.Laptopdetails();
System.out.println("++++++++++++++++++++++++++++++++++++++");

//object 2
	ClassLaptop s1=new ClassLaptop( "hp","hdd");
	s1.Laptopdetail();
	s1.Laptopdetails();
	System.out.println("++++++++++++++++++++++++++++++++++++++");

//object3 
	ClassLaptop s2=new ClassLaptop( "dell"," kcl");
	s2.Laptopdetail();
	s2.Laptopdetails();
	System.out.println("++++++++++++++++++++++++++++++++++++++");

//object4 
		ClassLaptop s3=new ClassLaptop( "lenovo");
		s3.Laptopdetail();
		s3.Laptopdetails();
		System.out.println("++++++++++++++++++++++++++++++++++++++");

//object5 
		ClassLaptop s4=new ClassLaptop( "acaser","lic");
		s4.Laptopdetail();
		s4.Laptopdetails();
		System.out.println("++++++++++++++++++++++++++++++++++++++");

}
}
