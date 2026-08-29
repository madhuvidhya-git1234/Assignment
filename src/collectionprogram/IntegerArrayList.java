package collectionprogram; 
import java .util.ArrayList;
public class IntegerArrayList {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(30);
		System.out.println(a);
		//remove int index
		a.remove(1);
		System.out.println(a);
		//remove object
		a.remove(20);
		System.out.println(a);
		
	}
	

}
