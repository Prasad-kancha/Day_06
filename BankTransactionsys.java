package Multithreading;

class Bank{
	int balance=1000;
	synchronized void withdraw(int amount) {
		if(balance >= amount) {
			System.out.println(
					Thread.currentThread().getName()+
					"withdrawing"
					+ amount);
			balance-=amount;
			System.out.println(
					"Remaining balance is :"
					+balance);
			
		}else {
			System.out.println("Insufficient balance");
		}
	}
}
public class BankTransactionsys {
    public static void main(String[] args) throws Exception {
	  
    	Bank b=new Bank();
    	Thread t1=new Thread(()->{
    		b.withdraw(700);
    		
    	},"user-1");
    	
    	Thread t2=new Thread(()->{
    		b.withdraw(7600);
    		
    	},"user-2");
    	
    	t1.start();
    	t2.start();
    }
}
