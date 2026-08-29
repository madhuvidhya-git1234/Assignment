package stringproram;

public class ToggleCase {
	public static void main(String[] args) {
	String s=" JavaProgrammin";
	String newstring="";
	for(int i=0;i<s.length();i++);
	{
		char ch=s.charAt(i);
		if((ch>='a' &&ch<='z')) {
			ch=(char)(ch-32);
			newstring +=ch;	
			
		}
		else {
			ch=(char)(ch+32);
			newstring+=ch;
		}	
	}
	}

}
