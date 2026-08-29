package assignment;

public class StudentClass {
//two non static variable	
	int id;
	String name;
	int age;
	String course;
	double mark;
//two static variable
	String collegename;
	static int count;
	
	//default constructor
	StudentClass()
	{
		
	}
//parametarized constuctor	 non static variable
	public StudentClass(int id,String name,int age,String course,double mark)
	{
		//intialize tha parametarized constuctor non static variable
		this(id,name);//calling statment
		this. id=id;
		this.name=name;
		this.age=age;
		this.course=course;
		this.mark=mark;	
	}
	//create another constuctor	
	public StudentClass(int id,String name )
	{
		this. id=id;
		this.name=name;
	}
	 //non static method
			public void  studentdetails() {
				System.out.println("id is:" +id);
				System.out.println(" name is:" +name);
				System.out.println("age is:" +age);
				System.out.println("course is:" + course);
				System.out.println(" mark:" +mark);
			}
			//static method
				public static void collagedetail() {
					System.out.println("MECW");
					System.out.println(234);
				}
					
				}
				
			
			
			

