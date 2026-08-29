package has_a_relation;
 public class DriverHumanHeart{
		public static void main (String [] args) {
			Human h=new Human( 123,"female" , new Heart(  14,89));
			h.humandetails();
			h.h.heartdetails();
		}
	}

