package Multithreading;

//import java.util.*;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task implements Runnable{
	public void run() {
		System.out.println(
				Thread.currentThread().getName()
				+"  Executing task");
	}
}

public class Threadpool {
  public static void main(String[] args) {
	  
	ExecutorService service= Executors.newFixedThreadPool(3);
	for(int i=1;i<=5;i++) {
		service.execute(new Task());
	}
	service.shutdown();
}
}
