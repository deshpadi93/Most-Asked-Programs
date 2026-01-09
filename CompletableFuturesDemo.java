package com.work;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CompletableFuturesDemo {

	public static void main(String[] args) throws Exception {
		ExecutorService e = Executors.newFixedThreadPool(2);
		Callable<List<Integer>> c = () -> {
			return IntStream.range(0, 10).boxed().collect(Collectors.toList());
		};
		Future<List<Integer>> f = e.submit(c);
		// you cant complete future manually, cant chain / combine it, no exception
		// handling

		// runAsync() Executes Runnable task asynchronously, without returning result.
		// supplyAsync() Executes a Supplier task asynchronously and returns a result.
		CompletableFuture<List<Integer>> cf = CompletableFuture.supplyAsync(() -> {
			List<Integer> res = null;
			try {
				res = c.call(); // this is how you can submit callable task to completable future
				// here u can pass executor else it will take thread from fork join pool
				System.out.println("Using thread: " + Thread.currentThread().getName());
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			return res;
		}, e);

		CompletableFuture<List<Integer>> cf2 = CompletableFuture.supplyAsync(() -> {
			List<Integer> res = null;
			try {
				res = c.call();
				System.out.println("Using thread: " + Thread.currentThread().getName());
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			return res;
		});

		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
			System.out.println("Thread from run async: " + Thread.currentThread().getName());
			IntStream.range(0, 10).boxed().forEach(System.out::print);
		});

		System.out.println("From Completable Future supply async : " + cf.get());
		System.out.println("From Completable Future run async: " + future.get());

		// chain multiple futures together
		// Void and void are different
		CompletableFuture<Void> cf1 = CompletableFuture.supplyAsync(() -> {
			return "Aditya";
		}).thenApplyAsync((user) -> {
			return user + " Deshpande";
		}).thenAcceptAsync((s) -> {
			System.out.println("returning last step : " + s);
		});

		cf1.get();

		// combine multiple futures together
		// thenCompose (Combining Dependent Asynchronous Tasks):
		// thenCombine (Combining Independent Asynchronous Tasks):

		// CompletableFuture.allOf()- This returns a new CompletableFuture<Void> that
		// completes only when all of the provided CompletableFuture instances have
		// completed.

		// CompletableFuture.anyOf()-This returns a new CompletableFuture<Object> that
		// completes as soon as any one of the provided CompletableFuture instances
		// completes

		CompletableFuture<String> fetchUser = CompletableFuture.supplyAsync(() -> {
			return "Aditya";
		});

		CompletableFuture<String> welcomeUser = fetchUser.thenCompose(user -> CompletableFuture.supplyAsync(() -> {
			return "SignedUp : " + user;
		}));
		System.out.println("then compose : " + welcomeUser.get());

		CompletableFuture<Integer> basePrice = CompletableFuture.supplyAsync(() -> {
			return 100;
		});
		CompletableFuture<Integer> taxPrice = CompletableFuture.supplyAsync(() -> {
			return 30;
		});

		CompletableFuture<Integer> combined = basePrice.thenCombine(taxPrice, (a, b) -> {
			return a + b;
		});
		System.out.println("then combine : " + combined.get());

		e.shutdown();

	}

}
