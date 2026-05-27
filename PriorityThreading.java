package Multithreading;

class MyThread extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println(
					Thread.currentThread().getName()+" "+ i );
		}
	}
}

public class PriorityThreading {

	
	public static void main(String[] args) {
		
		MyThread t1=new MyThread();
		MyThread t2=new MyThread();
		MyThread t3=new MyThread();

		t1.setName("low priority");
		t2.setName("normal priority");
		t3.setName("high priority");
		
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		
		System.out.println(t1.getName()+" :"+t1.getPriority());
		System.out.println(t2.getName()+" :"+t2.getPriority());
		System.out.println(t3.getName()+" :"+t3. getPriority());


	}
}
