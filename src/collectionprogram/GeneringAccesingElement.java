package collectionprogram;
import  java.util.ArrayList;
import java.util.Iterator;
public class GeneringAccesingElement {
	public static void main(String[] args) {
		ArrayList <Integer> a=new ArrayList  <>();
		
		a.add(12);
		a.add(30);
		a.add(45);
		a.add(50);
		a.add(30);
		System.out.println(a);
		//for eachloop
		for (    int i:a)
		{
			System.out.println( i+ " ");
		}
		//iterater
		 Iterator <Integer> i=a.iterator();
		while(i. hasNext()) {
			System.out.println( i.next());
					
			}
			
			
		}
		
	}
	


