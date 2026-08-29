package has_a_relationagrigation;

public class DriverSimMobile {
	public static void main (String[]arg) {
		Mobiles m =new Mobiles( " oppo"," blue");
		m.mobileDetails() ;
		m.insertSim("blue",78);
		m.s.simDetails();
		m.removeSim();
			

}
}