package Multithreading;

//import java.util.*;

class Myclass extends Thread{
	
	public void run() {
		
		for(int i=1;i<=5;i++) {
			System.out.println("message "+i);
		}
		try {
			Thread.sleep(2000);
		}catch(Exception e) {
			
		}
	}
}
public class JoinSequntial {
	public static void main(String[] args) throws Exception {
		
		Myclass t=new Myclass();
		t.start();
		
		t.join();
		System.out.println("main method");
		
	}
}
