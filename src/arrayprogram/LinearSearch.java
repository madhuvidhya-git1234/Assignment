package arrayprogram;

public class LinearSearch { 
	public static void main(String[] args) {

int[] a= { 10,20,30,40,50};
int key=30;
boolean found=false;
for ( int i=0 ;i<a.length;i++) {
	if(key==a[i]) 
		{
			found =true;
			break;
		} }
		if( found) {
			System.out.println( " Element found:"+i);
		
		}
		else {
			System.out.println("Element is not found");
		}
		
	}
}
		

