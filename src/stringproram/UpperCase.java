package stringproram;

public class UpperCase { 
	public static void main(String[] args) {
		String s= "java";
		String newstring="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if( ch>='a'&& ch<='z') {
				ch=(char)(ch-32);
				newstring +=ch;
			}
			else {
				newstring +=ch;
				
			}
		} 
		System.out.println(newstring);
	
}

}
