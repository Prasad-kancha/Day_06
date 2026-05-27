package Multithreading;

public class RunnableLamda {
     public static void main(String[] args) {
		Runnable task=()->{
			for(int i=1;i<=5;i++) {
				System.out.println(
						Thread.currentThread().getName()+" "+ i );
				System.out.println(
						Thread.currentThread().getName()+" "+i);
			}

		};
		
		Thread t=new Thread(task);
		t.start();
		
	}
}
