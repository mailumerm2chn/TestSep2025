package interview;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CompletableFutureExamplev {

	public static void main(String[] args) throws Exception {

		Runnable task0 = () -> {
			System.out.println("Runnable run method in task0");
		};
//Thread thread = () -> { System.out.println(""); }; // This is not possible for lamda creation it should be functional interface.

		Thread task1 = new Thread(() -> {
			System.out.print("\nfirst thread = " + Thread.currentThread().getName() + " \n ");
			for (int i = 0; i < 5; i++) {
				System.out.println("task1 = " + Thread.currentThread().getName() + " i = " + i);
//				try {
//					Thread.sleep(1000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
			}
		});
		Thread task2 = new Thread(() -> {
			System.out.print("\nsecond thread = " + Thread.currentThread().getName() + " \n ");
			for (int i = 0; i < 5; i++) {
				System.out.println("task2 = " + Thread.currentThread().getName() + " i = " + i);
			}
		});

		CompletableFuture<Void> completableFuture1 = CompletableFuture.runAsync(task1);

		CompletableFuture<Void> completableFuture2 = CompletableFuture.runAsync(task2);

		System.out.println("This is Main Thread = " + completableFuture1.join());
		System.out.println("This is Main Thread = " + Thread.currentThread().getName());
		System.out.println("This is Main Thread = " + completableFuture2.join());

//		Thread task3 = new Thread(() -> {
//			return "";
//		});
		CompletableFuture<String> completableFuture3 = CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			return " processed data1";
		});
		CompletableFuture<String> completableFuture4 = CompletableFuture.supplyAsync(() -> {
			return " processed data2";
		});
		
		String firstResponse = completableFuture3.get();
		String secondResponse = completableFuture4.get();
		
		System.out.println("firstResponse = " + firstResponse);
		System.out.println("secondReponse = " + secondResponse);

		Callable<String> callable = () -> {
			return "callable string response";
		};
		String callableResponse = callable.call();
		System.out.println(callableResponse);

		ExecutorService executorService = Executors.newSingleThreadExecutor();
		Future<String> future = executorService.submit(callable);
		String executorServiceCallableResponse = future.get();
		System.out.println("executorServiceCallableResponse = " + executorServiceCallableResponse);
		executorService.shutdown();
//		task1.start();
//		task1.join();
//		task2.start();
	}

}
