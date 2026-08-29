package opps;

public class TeddyBear {
	private int size;
	private String name;
	//getter
	public int  getsize() {
		return size;
	}
	public String  getname() {
		return name;
	}
	
	//setter
	public void setsize(int size)
	{
		this.size=size;
	}

	public void  setname( String name)
	{
		this.name=name;
				
	}
	public class driverteddybear{
		public static void main(String[]args) {
			TeddyBear s=new TeddyBear();
			System.out.println(s. getsize());
			System.out.println(s. getname());
			s.setsize(45);
			s.setname("madhu");
			System.out.println(s.getsize());
			System.out.println(s.getname());
			
		}
	}
	
}

