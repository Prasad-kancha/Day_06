package Multithreading;

class RunnableEx implements Runnable{
	
	public void run() {
		
		for(int i=1;i<=5;i++) {
			System.out.println(
					Thread.currentThread().getName()+" : "+ i );
		}
	}
}

public class RunnableExaplem {

	public static void main(String[] args) {
		
		RunnableEx task=new RunnableEx();
		//RunnableEx t2=new RunnableEx();
		//RunnableEx t3=new RunnableEx();

		//t1.run();
		
		Thread t1=new Thread(task);
		Thread t2=new Thread(task);
		//Thread t3=new Thread(task);
		
		t1.start();
		t2.start();
		//t3.start();
		
		
		
	}
}
