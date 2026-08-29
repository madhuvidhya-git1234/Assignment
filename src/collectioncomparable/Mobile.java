package collectioncomparable;

import java.util.ArrayList;
import java.util.Collections;

public class Mobile implements Comparable<Mobile> {
	int price;
	String brand;
	String color;
	Mobile(int price,String brand,String color)
	{
		this.price=price;
		this.brand=brand;
		this.color=color;
	}
	public String toString() {
		return price+" "+brand + " "+color;
	}
	public int compareTo(Mobile m) {
		return this.price-m.price;
	}
}
	class DriverMobile{
		public static void main(String[] args) {
			ArrayList <Mobile> a=new ArrayList <Mobile>();
			a.add(new Mobile(40000,"oppo","blue"));
			a.add(new Mobile(20000,"vivo","block"));
			a.add(new Mobile(30000,"redme","pink"));
			Collections.sort(a);
			System.out.println(a);
		}
	}


