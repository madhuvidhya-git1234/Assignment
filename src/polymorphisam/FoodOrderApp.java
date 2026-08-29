package polymorphisam;
public class FoodOrderApp {
public void app(){
     System.out.println( " food order");
}
}
class zomoto  extends FoodOrderApp{
	public void app() {
		System.out.println( " food order in zomoto");
	}
}
class swiggy extends FoodOrderApp{
	public void app() {
		System.out.println( " food order in swiggy");
	}
}
// driver class
class DriverFoodOrderAppzomotoswiggy{
	public static void main (String []args) {
		FoodOrderApp f=new zomoto();
		FoodOrderApp f1=new swiggy();
		f.app();
		f1.app();
		
	}
}
