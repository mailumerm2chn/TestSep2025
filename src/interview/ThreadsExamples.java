package interview;

class MyThread extends Thread {
	public void run() {
		System.out.println(this.getName() + "is created");
	}
}

class MyRunnable implements Runnable {
	public void run() {
		System.out.println("Runnable interface thread created = " + Thread.currentThread().getName());
	}
}

public class ThreadsExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Thread started");
		new MyThread().start();

		new ThreadsExamples().getAnanymousClassThread();
		new ThreadsExamples().getAnanymousClassThreadUsingLambda();
		new ThreadsExamples().getAnanymousInterfaceThread();
		new ThreadsExamples().getAnanymousInterfaceThreadUsingLambda();
		Thread runnableThread = new Thread(new MyRunnable());
		runnableThread.start();
		System.out.println("Thread Completed");
	}

	void getAnanymousClassThread() {
		new Thread() {
			public void run() {
				System.out.println("Ananymouse thread is created = " + this.getName());
			}
		}.start();

	}

	void getAnanymousClassThreadUsingLambda() {
		new Thread(() -> {
			System.out.println("Ananymouse thread using lambad is created = " + Thread.currentThread().getName());
		}).start();

	}

	void getAnanymousInterfaceThread() {
		new Thread(new Runnable() {
			public void run() {
				System.out.println("Ananymouse runnable interface is created = " + Thread.currentThread().getName());
			}
		}).start();
	}

	void getAnanymousInterfaceThreadUsingLambda() {
		new Thread(() -> {
			System.out.println(
					"Ananymouse runnable interface using lambda is created = " + Thread.currentThread().getName());
		}).start();
	}

}
