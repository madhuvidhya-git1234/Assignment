package daysevenassignment;
import java.util.Scanner;
public class NullPointerDemo {
	public static void main ( String []args) {
		Scanner s= new Scanner( System.in);
		System.out.println( "  enter tha String value");
		String a=s. next ();
		String name =null;
		System.out.println( " start");
		try 
			System.out.println( name.length());
		}
		catch( NullPointerException n ) {
			n.printStackTrace();
			
		}
		
		System.out.println(  " end");
		
	}
 
	
	
	
	
	
	
	
}
