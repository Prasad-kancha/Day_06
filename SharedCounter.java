package Multithreading;

//import java.util.*;
class counter{
	int count=0;
	void increment() {
		synchronized(this) {
			count++;
		}
	}
}
public class SharedCounter {
    public static void main(String[] args) throws Exception  {
		counter c=new counter();
		
		Thread t1=new Thread(()->{
			for(int i=0;i<=1000;i++) {
				c.increment();
			}
		});
		
		Thread t2=new Thread(()->{
			for(int i=0;i<=1000;i++) {
				c.increment();
			}
		});
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Final count is :"+c.count);
	}
}
