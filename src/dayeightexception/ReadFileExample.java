package dayeightexception;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadFileExample {
public static void main(String[] args) {
	try {
		FileInputStream f=new FileInputStream("C:\\Users\\priks\\OneDrive\\Desktop\\mahendra.txt");
		try {
			int ascii=f.read();
			while(ascii != -1)
			{
				System.out.print((char)ascii);
				ascii=f.read();
			}
			
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	} catch (FileNotFoundException e) {
		
		e.printStackTrace();
	}
	
}
}



