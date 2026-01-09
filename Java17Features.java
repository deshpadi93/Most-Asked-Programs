package com.work;

public class Java17Features {

	public static void main(String[] args) {

		int day = 1;
		switch (day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		}

		// record obj initialize, arg passing is mandatory default constructor not
		// provided by default
		EmployeeRecord e = new EmployeeRecord(1, "emp1");
		System.out.println(e.Name());
		System.out.println(e.id());
		EmployeeRecord e1 = new EmployeeRecord(2, "emp2");

		// Pattern Matching for instanceof
		// Before
		Object obj = "test";
		if (obj instanceof String) {
			String s2 = (String) obj;
			System.out.println("s2: before pattern matching " + s2);
		}

		// now
		if (obj instanceof String s2) {
			System.out.println("s2: after pattern matching " + s2);
		}

	}

	String abc(int day) {

		switch (day) {
		case 1 -> System.out.println("Integer: " + (day * 2));
		default -> System.out.println("Unknown type!");
		}

		return switch (day) {
		case 1 -> "Monday";
		default -> "abc";
		};
	}

}

//only these permitted classes can extend Vehicle
//sub-classes like Car should be final and should extend Vehicle mandatory otherwise compile error
sealed class Vehicle permits Car, Bike {
}

final class Car extends Vehicle {
}

//even non-sealed class should extend sealed class otherwise compile error
// no need to have non-sealed class as final as it can be extended by any other class
non-sealed class Bike extends Vehicle {
}

// this is allowed as Bike is non-sealed class
class OutSide extends Bike {
}

//Record Classes: data carrying classes like dao & dto
//before record we had to write equals, hashcode, tostring, getters etc manually, Too much boilerplate code
//Records are immutable data classes/
//Immutable fields (no setters).
//Generated constructor, equals(), hashCode(), and toString().
record EmployeeRecord(int id, String Name) {
	// we can also define a compact constructor
	// remember, this is not default constuctor this is just to check if any param
	// is valid or not default constructor is like Emp(){} but here we are not using
	// ()
	public EmployeeRecord {
		if (Name.length() <= 0) {
			System.out.println("Invalid");
		}
	}

}
