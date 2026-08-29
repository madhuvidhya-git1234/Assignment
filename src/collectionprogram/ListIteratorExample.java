package collectionprogram;
import java.util.ArrayList;
import java.util.ListIterator;
public class ListIteratorExample {
	public static void main(String[] args) {
		ArrayList< Integer> a= new ArrayList<>();
    a.add(12);
	a.add(30);
	a.add(45);
	a.add(50);
	a.add(30);
	System.out.println( a);
	// list iterator
	ListIterator <Integer> i1=  a.listIterator();
	//for ward direction
	while(i1. hasNext()) {
		System.out.println( i1.next() + " ");
	}	
	// backword direction
	while(i1.hasPrevious()) {
		System.out.println(i1.previous() + " ");
	}		
	}
}
