package com.work;

import java.util.ArrayList;
import java.util.List;

public class MultithreadProducerConsumer {

	List<Integer> ls = new ArrayList<>();
	int capacity = 1;
	int counter = 0;

	public synchronized void producer() {
		while (counter <= 10) {
			if (ls.size() == capacity) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			ls.add(counter);
			System.out.println("Produced : " + counter);
			counter++;
			notifyAll();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized void consumer() {

		while (counter <= 10) {
			if (ls.size() == 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			int item = ls.remove(0);
			System.out.println("Consumed : " + item);
			notifyAll();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		MultithreadProducerConsumer obj = new MultithreadProducerConsumer();
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				obj.producer();
			}
		});
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				obj.consumer();
			}
		});
		t1.start();
		t2.start();
	}

}
