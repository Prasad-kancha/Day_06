package Multithreading;

//import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Mytask implements Callable<Integer>{
	public Integer call() {
		return 10+20;
	}
}

public class AsyncEx {
    public static void main(String[] args)throws Exception {
		ExecutorService service=Executors.newSingleThreadExecutor();
		Future<Integer> result=service.submit(new Mytask());
		System.out.println(result.get());
		service.shutdown();
	}
}
