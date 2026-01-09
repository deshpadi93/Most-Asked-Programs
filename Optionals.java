package com.work;

import java.util.Optional;

//The Optional class in Java is part of the `java.util` package. 
//It was introduced in Java 8 to provide a container object that may or may not contain a non-null value. 
//This class is used to represent optional values instead of using `null` to indicate the absence of a value,
//which helps in avoiding `NullPointerException` and writing cleaner, more expressive code.
//An `Optional` is a container object which may or may not contain a non-null value. It provides methods to:
//Check whether a value is present or not.
//- Retrieve the value if present.
//- Provide an alternative value if the value is not present.
//- Execute actions based on whether the value is present or not.

public class Optionals {

	public static void main(String[] args) {
		beforeAndAfterOptionals();
	}

	public static void beforeAndAfterOptionals() {
		String studentName = null;

		// Before optionals null check
		if (studentName != null) {
			System.out.println("before optionals if block : " + studentName.toUpperCase());
		} else {
			studentName = "abc";
			System.out.println("before optionals else block : " + studentName.toUpperCase());
		}

		// after optionals null check
		Optional<String> opt = Optional.of(studentName); // Throws: NullPointerException if the value provided is null
		if (opt.isPresent()) {
			System.out.println("is present true : " + studentName.toUpperCase());
		} else {
			System.out.println("is present false : " + opt.get());
		}

		studentName = null;
		Optional<String> opt1 = Optional.ofNullable(studentName);// If value is null then the Optional will be empty
		System.out.println("of nullable opt1 :" + opt1);
		Optional<String> opt2 = Optional.empty();// Creates an empty Optional object with no value/null value.
		System.out.println("of empty opt2 :" + opt2);
		Optional<String> opt3 = Optional.ofNullable("GET");
		System.out.println("get method : " + opt3.get()); // get() NoSuchElementException if the Optional is empty.
		String orElseVal = opt1.orElse("DefaultValue");// orElse() Returns: defaultValue if the Optional is empty.
		System.out.println("Or Else : " + orElseVal);
		String orElseGet = opt1.orElseGet(()->{return "DefaultValSupplier";});//orElseGet(Supplier<T> supplier) 
		System.out.println("Or Else Get  : " + orElseGet);// Invokes the supplier function to provide alternative
													 //  value if the Optional is empty.
		
		opt3.ifPresent(e->System.out.println("from if present consumer: "+e));//ifPresent(Consumer<? super T> consumer)
																		//Executes the specified consumer
		
		opt1.orElseThrow(()->new IllegalArgumentException("opt1 is empty"));

	}

}
