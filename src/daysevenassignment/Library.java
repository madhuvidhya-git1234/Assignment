package daysevenassignment;

 abstract public class  Library {
 static int a;// static variable
 String s;//  non static variable
 //creating  the constructor
 Library( String s ){
	 this.s=s;
 }
   public abstract void m1();
   public abstract void m2() ;
 }  
 // creating tha  concreate class
 class Book extends Library{
	 Book( String s){
		 super (s);}
	public void m1() {
		System.out.println( " I am from method m1");
	}
	public void m2() {
		System.out.println(  " I  am from method m2 ");
		 
	 }
 }
 class DriverLibraryBook {
	 public static void main (String [] args) {
		 Book b= new Book( "  p");
		 System.out.println (b.a );
		 System.out.println( b.s);
		 b.m1(); b.m2();
		 
	 }
 }
 
