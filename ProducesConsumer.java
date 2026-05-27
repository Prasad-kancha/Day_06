package Multithreading;

class company{
	int item;
	boolean produced=false;
	
	synchronized void produce(int items){
			while(produced) {
				try {
					wait();
				}catch(Exception e) {
					
				}
			}
			
			this.item =item;
			System.out.println("produced "+ item);
			produced=true;
			notify();
			
	}
	synchronized void consume() {
		while(!produced) {
			try {
				wait();
			}catch(Exception e) {
				
			}
		}
		System.out.println("consumed"+ item);
		produced=false;
		notify();
	}
}
public class ProducesConsumer {
    public static void main(String[] args) {
		company c=new company();
		
		Thread producer=new Thread(()->{
			for(int i=1;i<=5;i++) {
				c.produce(i);
			}
		});
		
		Thread consume=new Thread(()->{
			for(int i=1;i<=5;i++) {
				c.produce(i);
			}
		});
		
		producer.start();
		consume.start();
	}
}
