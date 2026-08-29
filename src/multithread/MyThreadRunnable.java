package multithread;

	public class MyThread implements Runnable {
		//thread 1  overriding run() is manditary in runnable
			@Override
			public void run() {
				int i=1;
				while(i<=10)
				{
					System.out.println("hiii...."+i);
					i++;
				}
				
			}
		//thread2
			public static void main(String[] args) {      //INTERNALLY the start is in thread
				MyThread m =new MyThread();
				Thread t=new Thread(m);
				t.start();
				
				for(int i=1;i<=20;i++) {
					System.out.println("chlmm......"+i);
}
			}}