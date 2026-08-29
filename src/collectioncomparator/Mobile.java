package collectioncomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Mobile {
	int price;
	String brand;
	String color;
	Mobile( int price,String brand,String color){
		this.price=price;
		this.brand=brand;
		this.color=color;	
	}
	public String toString() {
		return price+" "+brand+" "+color;
	
	}
}
	// creating class for perform sorting based on price
	 class SortPrice implements Comparator<Mobile>{
		public int compare(Mobile m1,Mobile m2) {
			return m1.price-m2.price;
		}
	}
	 
 
class DriverMobile{
	public static void main(String[] args) {
	ArrayList<Mobile> a=new ArrayList<Mobile>();
	a.add(new Mobile(1000,"vivo","yellow"));
	a.add(new Mobile(8000,"oppo","red"));
	a.add(new Mobile(5000,"redme","pink"));
	Collections.sort(a,new SortPrice());
	System.out.println( "sorted based on price:"+a);
	
}
}

