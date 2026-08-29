package stringproram;
import java.util.Scanner;
public class ReverseString {
	public static void main(String[] args) { 
		Scanner sc=new Scanner( System.in); 
		System.out.println( " Enter tha String value");
		String s=sc.next();
	
		String rev=" " ;  
		String temp=s;
		for ( int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			rev=ch+rev;
		} System.out.println( rev);
		if( temp.equals( rev))  {
			System.out.println("It is palindrom");
			}
			else {
				System.out.println( " It is not a palindrom"); 
			}
		
	}

	}



