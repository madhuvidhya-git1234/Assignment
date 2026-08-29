package dayeightexception;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;

public class FilleWriteExample {
public static void main(String[] args) throws FileNotFoundException {
	FileOutputStream f=new FileOutputStream("C:\\Users\\priks\\OneDrive\\Desktop\\mahendra.txt");
	PrintWriter p=new PrintWriter(f);
	p.print('c');
	p.println(123);
	p.print(false);
	p.flush();

}
}