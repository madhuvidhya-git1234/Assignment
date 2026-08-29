package has_a_relation;

public class DriverBatteryMobile {

		public static void main (String[]args) {
			Mobile m=new Mobile  ("oppo" , "block",1231 , new Battery("blue",126)) ; 
			m.mobiledetails();
			m.bat.batterydetails();
		}		
	}		
		

