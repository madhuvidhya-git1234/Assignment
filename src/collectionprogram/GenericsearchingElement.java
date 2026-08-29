package collectionprogram;
import java.util.ArrayList;
public class GenericsearchingElement {
	public static void main(String[]args){
		ArrayList <Integer> a=new ArrayList<> ();
		a.add(12);
		a.add(30);
		a.add(45);
		a.add(50);
		a.add(30);
		System.out.println(a);
		ArrayList <Integer> a1=new ArrayList<> ();
		a1.add(10);
		a1.add(20);
		a1.add(49);
		a1.add(50);
// contains (object)
		System.out.println ( a.contains(10));
		// containsAll(collection)
	a.containsAll(a1);
		System.out.println(a);
		//Index of(object)........>return tha first occurance
		System.out.println( a.indexOf(45));
		System.out.println(a.indexOf(60));
		//last indexof(object)..........> return to the last occurance
		
		System.out.println( a.lastIndexOf(30));
		System.out.println( a.lastIndexOf(50));
		
		
		
		
	}
	
	

}
