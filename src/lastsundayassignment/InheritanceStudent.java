package lastsundayassignment;

public class InheritanceStudent {
	String studentname ="madhu";
	int studentid =32;
	int age =23;
	String course="CSE";
}
	// child
class Teacher  extends InheritanceStudent{
	String studentname;
	int studentid;
	int age;
	String id;
	 public void m1() {
		System.out.println( super.course); 

	}
}

// driver class

class DriverTeacherInheritanceStudent{
       public static void main(String[]args) {
    	   InheritanceStudent e=new InheritanceStudent();
    	  System.out.println (" studentname is:" +e. studentname); 
    	  System.out.println( "studentid is :" +e. studentid);
    	  System.out.println(  "age is :"+ e.age);
    	  System.out.println( " course is :"+e.course);
    	   
       }
     
}

