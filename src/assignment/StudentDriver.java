package assignment;

public class StudentDriver {
	public static void main(String[]args) {
		//object 1
		StudentClass s=new StudentClass(1,"madhu",43,"CSE",100);
		s.studentdetails();
		StudentClass.collagedetail();
		System.out.println("--------------------------");
	
	//object 2
	StudentClass r=new StudentClass(2,"vidhya",53,"IT",200);
	r.studentdetails();
	StudentClass.collagedetail();
	System.out.println("--------------------------");
	//object 3
		StudentClass t=new StudentClass(3,"kaniga",633,"ECE",300);
		t.studentdetails();
		StudentClass.collagedetail();
		System.out.println("--------------------------");
}
}