package com.work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//FunctionalInterface contains only one abstract method (SAM — Single Abstract Method). 

public class FunctionalInterfaceJava8 {

	@FunctionalInterface // not mandatory, but to get compile error if u try to add another method here
	interface Funct {
		void dosomething();
	}

	@FunctionalInterface // no return, accept 1 arg
	interface Consumer<T> {
		void accept(T t);
	}

	@FunctionalInterface // returns boolean, accept 1 arg
	interface Predicate<T> {
		boolean test(T t);
	}

	@FunctionalInterface // always returns, accept nothing
	interface Supplier<T> {
		T get();
	}

	@FunctionalInterface // accepts something returns something
	interface Function<T, R> {
		R apply(T t);
	}

	public static void main(String[] args) {

		List<String> names = new ArrayList<>(Arrays.asList("abc", "adsasd", "hjdffr"));

		// 1. Consumer Example
		Consumer<String> c = e -> System.out.println(e);
		c.accept("\n Calling Consumer");// directly call OR call on list stream
		names.stream().forEach(e -> c.accept(e));

		Predicate<String> p = e -> e.length() > 3;
		System.out.println(p.test("abcd"));

		Function<String, String> toUpper = e -> e.toUpperCase();
		System.out.println(toUpper.apply("aditya"));

		Supplier<Double> s = () -> Math.random(); // consumer, predicate & function takes arg
													// supplier doesnt take arg hence ()->""; e->e 'e' wont come here
		System.out.println("Supplier : "+s.get());
	}

}
