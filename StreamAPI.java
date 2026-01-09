package com.work;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPI {

	static List<Employee> employees = Arrays.asList(new Employee(101, "Alice", "IT", 70000),
			new Employee(102, "Bob", "HR", 50000), new Employee(103, "Charlie", "IT", 80000),
			new Employee(104, "David", "Finance", 90000), new Employee(105, "Eva", "HR", 60000));

	static Map<String, Integer> employeesMap = new HashMap<>();

	public static void main(String[] args) {

		//return unique address list whose lenght >4 , avoid pv sindhu's address
		Map<String, List<String>> playerMap=new HashMap<>();
		playerMap.put("Hardik", Arrays.asList("Pune","Mumbai","Goa"));
		playerMap.put("PV Sindhu", Arrays.asList("Kolkata","Mumbai"));
		playerMap.put("Sachin", Arrays.asList("Pune","Goa", "Mumbai"));
		playerMap.put("Anil", Arrays.asList("Goa","Chennai","Bangalore"));
		flatMapProblem(playerMap);
		
		List<Integer> ls1 = Arrays.asList(1, 3, 5, 7, 7, 9, 9, 11, 11, 13);
		List<Integer> ls2 = Arrays.asList(2, 2, 4, 6, 8, 8, 10, 10, 12, 14);
		unionOfTwoListWithFlatMap(ls1, ls2);
		longestRepeatingWord("interview java stream api stream coding interview interview java java");
		employeeListProblems(employees);
		employeesMap.put("Alice", 70000);
		employeesMap.put("Bob", 55000);
		employeesMap.put("Charlie", 60000);
		employeesMap.put("Peter", 60000);
		employeesMap.put("Diana", 75000);
		employeeMapProblems(employeesMap);
		firstRepeatingChar();
		flatMapProblem(playerMap);
	}

	public static void unionOfTwoListWithFlatMap(List<Integer> l1, List<Integer> l2) {

		List<Integer> ls = Stream.of(l1, l2).flatMap(Collection::stream).distinct().sorted()
				.collect(Collectors.toList());
		System.out.println(ls);

		findTwoSumEqualsTarget(ls, 22);
	}

	public static void findTwoSumEqualsTarget(List<Integer> ls, int target) {
		// 1st way
		List<String> ls2 = ls.stream().filter(e -> ls.contains(target - e)).map(e -> e + " + " + (target - e))
				.collect(Collectors.toList());

		// 2nd way
		List<List<Integer>> ls3 = ls.stream().filter(e -> ls.contains(target - e))
				.map(e -> Arrays.asList(e, target - e)).collect(Collectors.toList());
		System.out.println(ls3);
	}

	public static void longestRepeatingWord(String s) {
		List<Entry<String, Long>> map = Stream.of(s.split(" "))
				.collect(Collectors.groupingBy(e -> e, Collectors.counting())).entrySet().stream()
				.sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).collect(Collectors.toList());
		// "interview java stream api stream coding interview interview java java"
		// o/p: [java=3, interview=3, stream=2, coding=1, api=1]
		System.out.println("Sorted map according to count of repeated word:" + map);

		String s1 = Stream.of(s.split(" ")).collect(Collectors.groupingBy(e -> e, Collectors.counting())).entrySet()
				.stream().sorted(Collections.reverseOrder(Comparator.comparing(e -> e.getValue()))).findFirst()
				.map(e -> e.getKey()).get();
		System.out.println(s1);

		// EASY SOLUTION
		Map<String, Long> wordCount = Stream.of(s.split(" "))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("Map:" + wordCount);
		// now to make map into stream do following and find which word is repeated more
		// times
		// if 2 words repeated more time then return longest of them
		// (java & interview repeated 3 times then return interview as this is long
		// word)
		String res = wordCount.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
				.findFirst().get().getKey();
		System.out.println("res:" + res);
	}

	public static void employeeListProblems(List<Employee> employees) {

		// 1. Convert list to map
		Map<Integer, Double> map = employees.stream().collect(Collectors.toMap(e -> e.id, e -> e.salary));
		System.out.println("employee map:" + map);

		// 2. Group employee by dept
		Map<String, List<Employee>> byDept = employees.stream().collect(Collectors.groupingBy(e -> e.dept));
		System.out.println("group by dept:" + byDept);

		// 3. Avg salary by dept
		Map<String, Double> salMap = employees.stream()
				.collect(Collectors.groupingBy(e -> e.dept, Collectors.averagingDouble(e -> e.salary)));
		System.out.println("Avg salary by dept:" + salMap);

		// 4. Sort on basis of salary
		System.out.println("Sort by sal:" + employees.stream().sorted(Comparator.comparingDouble(e -> e.salary))
				.collect(Collectors.toMap(e -> e.name, e -> e.salary)));
	}

	public static void employeeMapProblems(Map<String, Integer> map) {
		// 1. Sort map on salary basis
		System.out.println("Sort Map by sal:");
		map.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.forEach(e -> System.out.print(e.getKey() + ":" + e.getValue() + ", "));

		// 2nd Highest Salary (salary 6000 is duplicate here)
		// Step 1: Group Map by Salary
		Map<Object, List<Object>> resMap = map.entrySet().stream().collect(
				Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.toList())));

		// Step 2: Convert Map<Object, List<Object>> to Map<Integer, List<String>>
		Map<Integer, List<String>> resMap1 = resMap.entrySet().stream()
				.collect(Collectors.toMap(e -> (Integer) e.getKey(),
						e -> e.getValue().stream().map(o -> (String) o).collect(Collectors.toList())));
		System.out.println("\nGroup Map by Salary : " + resMap);
		// Step 3: sort by key i.e. salary
		List<Entry<Integer, List<String>>> sortedSalary = resMap1.entrySet().stream()
				.sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).collect(Collectors.toList());
		System.out.println("sortedSalary List : " + sortedSalary);
		System.out.println("Second Highest Salary:" + sortedSalary.get(2).getKey());

		// Now if you dont want to convert Map<Obj, List<Obj>> to other map then
		// directly solve it in 1 step

		System.out.println("Second Highest Salary in 1 step:" +map.entrySet().stream()
				.collect(Collectors.groupingBy(Map.Entry::getValue,
						Collectors.mapping(Map.Entry::getKey, Collectors.toList())))
				.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
				.collect(Collectors.toList()).get(2).getKey());
	}
	
	public static void firstRepeatingChar() {
		String s="aabcddefghhijkll";
		//reason to use linked hash map is to preserve order of chars
		char firstRepeatingChar=s.chars().mapToObj(c->(char)c).
				collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
		.entrySet().stream().filter(e->e.getValue()>1).findFirst().get().getKey();
		System.out.println("First Repeating Char : "+firstRepeatingChar);
		char firstNonRepeating=s.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(e->e.getValue()==1).findFirst().get().getKey();
		System.out.println("First Non Repeating Char : "+firstNonRepeating);
	}
	
	public static void flatMapProblem(Map<String, List<String>> map) {
		//1. first filter on pv sindhu and get only list of addresses
		List<List<String>> list=map.entrySet().stream().filter(e->!(e.getKey().equalsIgnoreCase("PV Sindhu")))
		.map(e->e.getValue()).collect(Collectors.toList());
		System.out.println("list here:"+list);
		//2. flattern the list now with filter and >4 length
		System.out.println(list.stream().flatMap(l->l.stream()).distinct().filter(e->e.length()>4).collect(Collectors.toList()));
	}
}

class Employee {
	int id;
	String name;
	String dept;
	double salary;

	Employee(int id, String name, String dept, double salary) {
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
	}

	public String toString() {
		return id + " - " + name + " (" + dept + ") : " + salary;
	}
}