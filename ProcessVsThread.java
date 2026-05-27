package Multithreading;

//import java.util.*;

public class ProcessVsThread {
    public static void main(String[] args) {
    	
		System.out.println("Process Id :"+ProcessHandle.current().pid());
		
		Thread t=new Thread(()->{
			System.out.println("thread Running: "+ Thread.currentThread().getName());
		});
		
		t.start();
		
		System.out.println("Main thread: "+ Thread.currentThread().getName());
	}
}
