package stringproram;

public class SpcialCharater {
	public static void main(String[] args) {
		String s= "Q123%$a";
		int count=0;
		for ( int i=1;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(!(( ch >='0'&& ch <='9')||(ch>='a'&& ch<='z') ||( ch>='A'&& ch>='Z'))) {

	         count++;
	
}
		}	
		System.out.println( count);
		
	}

	}

