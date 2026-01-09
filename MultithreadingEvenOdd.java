package com.work;

public class MultithreadingEvenOdd {

	int counter = 0;

	public synchronized void printEven() {
		while (counter < 100) {
			if (counter % 2 != 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("Even Thread: " + counter);
			counter++;
			notify();
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized void printOdd() {
		while (counter < 100) {
			if (counter % 2 == 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("Odd Thread: " + counter);
			counter++;
			notify();
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {

		MultithreadingEvenOdd obj = new MultithreadingEvenOdd();

		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				obj.printEven();
			}
		});
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				obj.printOdd();
			}
		});

		t1.start();
		t2.start();

	}

}
