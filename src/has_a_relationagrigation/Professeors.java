package has_a_relationagrigation;
public class Professeors {
String pname;
int pid; 
// create constructor
Professeors(String pname,  int pid ){
	this.pname=pname;
	this.pid=pid;
}
// show the method
public void profssorsDeatails() {
System.out.println (" The pname is:"+pname );
System.out.println ( " The id is :"+pid);
}
}
// creating tha container class 
class Department {
	String dname;
	int did;
	Professeors p;
	//create constructor
	Department(String dname,int did){
		this.dname= dname;
	this.did=did;
	}
	// show tha method
	public void departmentDetails () {
		System.out.println( " the dname is :+ dname");
		System.out.println( " the did is:" +did);
	p= new Professeors( String name ,int id);
		
	}

		}

	
	

