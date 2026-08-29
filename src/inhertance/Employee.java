package inhertance;
public class Employee {
	// parent
	String ename ="madhu";
	int eid =32;
	int age =23;
	String team="office";
}
	// child
class Manager extends Employee{
	String ename;
	int eid;
	int age;
	String id;
	 public void m1() {
		System.out.println( super.team); 

	}
}

// driver class

class DriverEmployeeManager{
       public static void main(String[]args) {
    	  Employee e=new Employee();
    	  System.out.println (" ename is:" +e. ename); 
    	  System.out.println( "eid is :" +e. eid);
    	  System.out.println(  "age is :"+ e.age);
    	  System.out.println( " team is :"+e.team);
    	   
       }
     
}