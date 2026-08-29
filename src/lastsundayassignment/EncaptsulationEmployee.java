package lastsundayassignment;

public class EncaptsulationEmployee {

		 private int  eid;
		 private String ename;
		 private int salary;
		 private  int avail_leave;	 
	//creating getter and setter for ename
	public String getename() {
		return ename;
	}
	public void setename(String ename) {
		this.ename=ename;
	}
	//creating getter for salary
	 public int getsalary() {
		return salary;	
	}
		//creating setter for avail_leave
	public void setavail_leave(int avail_leave) {
		this.avail_leave=avail_leave;	
	}
	//creating a driver class
	public static void main (String []args) {
		EncaptsulationEmployee e=new EncaptsulationEmployee();


		System.out.println( e.getename());
		e.setename("madhu");
		System.out.println( "enmae is:"+ e. getename());
		System.out.println( e.getsalary());
		e.setavail_leave(6);
		
		 
		
		
	}
	}

