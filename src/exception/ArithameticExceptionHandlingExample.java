package exception;
import java.util.Scanner;
public class ArithameticExceptionHandlingExample {
	public static void main(String []arg) {
		Scanner s=new Scanner( System.in);
	System.out.println( " Enter the two integer value");
	int a=s.nextInt();
	int b=s.nextInt();
	System.out.println( " start ");
	try {
		System.out.println( a/b);
		
	}
	catch( ArithmeticException e) {
		e.printStackTrace();
	} 
	finally {
		s.close();
		System.out.println( "end");
	}
	
		
	}

}
