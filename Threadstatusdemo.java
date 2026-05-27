package Multithreading;

class StatusDemo extends Thread{
	public void run() {
			
		try {
			Thread.sleep(2000);
		}catch(Exception e) {
	}
 }
}
public class Threadstatusdemo {
     public static void main(String[] args) throws Exception  {
    	 
    	 Thread t=new Thread();
    	 
    	 System.out.println("stage 1:"+ t.getState());
    	 
    	 t.start();
    	 System.out.println("state 2:"+ t.getState());
    	 
    	 //Thread.sleep(500);
    	 Thread.sleep(2000);
    	 
    	 System.out.println("state 3:"+t.getState());
    	 
    	 t.join();
    	 System.out.println("state 4:"+t.getState());
    	 
     }
	
}
