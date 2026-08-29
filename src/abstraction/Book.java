package abstraction;
 abstract public class Book {
	int a=10;
	static String s="java";
	static double d;
	char c;
	static {
		System.out.println( "multiline static intializer");
	}
	{
		System.out.println( " multiline non static initializer");
	}
	//constructor
	Book(char c)
	{
		this.c=c;
	}
	public void m1() {
		System.out.println( " from m1 static method");
	}
	public  abstract void m2();
}
//child class
class EBook extends Book{
	EBook(char c){
		super(c);
	}
	public void m2(){
System.out.println	( "I am from child non static ");
	}
}	
	class DriverBookEBook{
		public static void main(String[] args) {
			EBook e=new EBook('p');
			System.out.println(e.a);
			System.out.println( Book.s);
			System.out.println(e.c);
			e.m1();
			e.m2();
		}

}
