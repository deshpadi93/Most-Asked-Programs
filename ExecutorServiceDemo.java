package com.work;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class ExecutorServiceDemo {

	public static void main(String[] args) {
		ExecutorService s = Executors.newFixedThreadPool(3);
		s.execute(new RunnableTask());
		Future<List<Integer>> f = s.submit(new CallTask());
		try {
			System.out.println("\nfuture from callable : " + f.get());
		} catch (Exception e) {
			e.printStackTrace();
		}
		s.shutdown();
	}
}

class RunnableTask implements Runnable {
	@Override
	public void run() {
		IntStream.range(0, 10).forEach(e -> System.out.println(e));
	}
}

class CallTask implements Callable {
	@Override
	public List<Integer> call() {
		// boxed()-It converts a primitive stream into a stream of wrapper objects.
		return IntStream.range(0, 10).boxed().collect(Collectors.toList());
	}
}
