package has_a_relation;
public class Heart {
	int heartrate;
	int heartsize;
	//craeting the parameterized constructor
	Heart (int heartrate,int heartsize){
		this.heartrate=heartrate;
		this.heartsize=heartsize;
	}
	//show the public method
	public void heartdetails() {
		System.out.println( "Iam heart");
	    System.out.println(" The heartrate:"+ heartrate);
	    System.out.println( " the heartsize:"+heartsize);
	}	}
// creating the another class
	class Human {
		int age;
		String gender;
		Heart h; 
		//creating the parameterized constructor
		Human( int age,String gender ,Heart h){
		this.age=age;
		this.gender=gender;
		this.h=h;
	
		}
	
		
		//show the main method
		public void humandetails () {
			System.out.println( " Iam from human");
			System.out.println(  "tha age is :"+age);
			System.out.println ("the gender is:"+gender  );	
		
		}
	}


