package multithread;

public class Example extends Thread {
	public void run()
	{
		int i=1;
		while(i<=10)
{
			System.out.println("hiii...."+i);
			i++;
		}
	}
	
	//thread 2
	public static void main(String[] args) {
		Example e=new Example();
		e.start();
		
		int i=1;
		while(i<=20)
		{
			System.out.println("hello....."+i);
			i++;
		}
	}
}

