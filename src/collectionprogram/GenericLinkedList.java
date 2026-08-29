package collectionprogram;
import java.util.LinkedList;
public class GenericLinkedList {
	public static void main(String[] args) {
		LinkedList<String> a=new LinkedList<String>();
		a.add("madhu");
		a.add(" archana");
		a.add(" alagar");
		System.out.println(a);
	LinkedList<String> b=new LinkedList<String>();
	b.add("kaniga");
	b.add(" lakshmi");
	b.add(" aksay");
	System.out.println(b);

a.addAll(b);
System.out.println( a);
a.add(0,"super");
System.out.println(a);
   a.  addAll(1,b);
   System.out.println( a);
     
}
}