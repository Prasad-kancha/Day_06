package Multithreading;

//import java.util.*;

public class DelayedPrint {
    public static void main(String[] args) throws Exception{
    	for(int i=1;i<=5;i++) {
    		System.out.println("Message "+ i);

    		Thread.sleep(2000);
    	}
    	System.out.println("completed");
	}
}
