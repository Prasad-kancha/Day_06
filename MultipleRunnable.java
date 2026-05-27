package Multithreading;

class Number implements Runnable{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println(
					Thread.currentThread().getName()+" "+ i);
		}
	}
}

class Alphabet implements Runnable{
	public void run() {
		for(char ch='a';ch<='e';ch++) {
			System.out.println(
					Thread.currentThread().getName()+" "+ ch);
		}
	}
}
public class MultipleRunnable {

	public static void main(String[] args) {
		
		//Number num=new Number();
		//Alphabet alp=new Alphabet();
		
		Thread t1=new Thread(new Number());
		Thread t2=new Thread(new Alphabet());
		
		t1.start();
		t2.start();
		
	}
}
