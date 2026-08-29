package collectioncomparable;

import java.util.ArrayList;
import java.util.Collections;

public class BlackBoard implements Comparable<BlackBoard> {
	int size;
	String color;
	BlackBoard ( int size,String color){
		this.size=size;
		this.color=color;	
	}
	public String toString() {
		return size+" "+color
	}
	public int compareTo(BlackBoard b) {
		return this.color. compareTo( b.color);
	}

}
class DriverBlackBoard {
	public static void main(String[] args) {
	ArrayList <BlackBoard> a=new ArrayList<BlackBoard>();
	a.add(new BlackBoard(150,"blue"));
	a.add(new BlackBoard(200,"pink"));
	a.add(new BlackBoard(100,"red"));
	Collections.sort(a);
	System.out.println( a);
	
}
}