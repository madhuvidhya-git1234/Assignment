package collectioncomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Blockboard {
	String color;
	int size;
	Blockboard( String color,int size){
		this.color=color;
		this.size=size;
	}
	public String toString() {
		return color+" "+size;
	}

}
// creating class perform based on tha color
class SortColor implements Comparator<Mobile>{
	public int compare(Mobile m1,Mobile m2) {
		return m1.price-m2.price;
	}
}
class DriverBlockboard{
	public static void main(String[] args) {
		ArrayList<Blockboard> a=new ArrayList<Blockboard>();
		a.add(new Blockboard( "blue",12));
		a.add(new Blockboard( "red",50));
		Collections.sort(a,new SortColor());
		System.out.println(a);
	}
}