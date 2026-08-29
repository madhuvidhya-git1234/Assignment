package collectionprogram;
import java.util.ArrayList;
public class GenericArrayListRemove {
	public static void main (String []args){
	ArrayList<String> a=new ArrayList<String>();
	a.add("mango");
	a.add("kivi");
	a.add("banana");
	System.out.println(a);
//remove (object)
	a.remove("mango");
	System.out.println(a);
//remove(intb index)
	a.remove(1);
	System.out.println(a);
// removeAll(collection)
	ArrayList<String> a1=new ArrayList<String>();
	a1.add("mango");
	a1.add("kivi");
	a1.add("banana");
	ArrayList<String> a2=new ArrayList<String>();
	a2.add("mango");
	a2.add("kivi");
	a2.add("madhu");
	//a1.removeAll(a2);
	//System.out.println(a1);
	a1.retainAll(a2);
	System.out.println(a1);
	

	
}
	
}
//
