package stringproram;

public class LowerCase {
	public static void main(String[] args) {
		{
			String s="MADHUVIDHYA";
			String newstring="";
			for( int i=0;i<=s.length();i++) {
				char ch=s.charAt(i);
				if( ch>='A'&& ch<='Z') {
					ch=(char)(ch+32);
					newstring +=ch;
				}
				else {
					newstring +=ch;
					
				}
			} 
			System.out.println(newstring);
		
			}
			
		}
	}


