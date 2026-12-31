package com.java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Emp {
	String name;
	int age;
	double salary;

	public Emp(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp{" +
				"name='" + name + '\'' +
				", id=" + age +
				", salary=" + salary +
				'}';
	}
}

public class StreamDemo {
	public static void main(String[] args) {

//		// Approach 1
//		Stream<Integer> s1 = Stream.of(12,34,5,6,8);
//
//		ArrayList<Integer> al = new ArrayList<>();
//		al.add(12);
//		al.add(45);
//		al.add(100);
//
//		// Approach 2
//		al.stream()
//				.filter(n -> n%2==0)
//				.forEach(n -> System.out.println(n));
//
//		List<String> names = Arrays.asList("Suseendar","Jeeva","Akil","Sivakumar");
//
//		names.stream()
//				.filter(n -> n.startsWith("S"))
//				.forEach(n -> System.out.println(n));

		// 100000 ,
		// 50000
/*
		Emp e1 = new Emp("Suseendar",1001,50000.0);
		Emp e2 = new Emp("Jeeva",1003,30000.0);
		Emp e3 = new Emp("Akil",1002,70000.0);

		ArrayList<Emp> k = new ArrayList<>(Arrays.asList(e1,e2,e3));

		k.stream()
				.filter(n -> n.salary > 50000)
				.forEach(n -> System.out.println(n));

		k.stream()
				.map(e -> e.name.toUpperCase())
				.forEach(n -> System.out.println(n));

		List<String> names = Arrays.asList("Ashok", "Anil", "Raju", "Rani", "John", "Akash", "Charles");

		names.stream()
				.filter(e -> e.startsWith("A"))
				.map(name -> name + " - " + name.length())
				.forEach(n -> System.out.println(n)); */

		// Print Emp Name with Emp age whose salary is >= 50,000 using Stream API.

		Emp e1 = new Emp("Suseendar",22,50000.0);
		Emp e2 = new Emp("Jeeva",24,30000.0);
		Emp e3 = new Emp("Akil",27,70000.0);

		ArrayList<Emp> k = new ArrayList<>(Arrays.asList(e1,e2,e3));

		k.stream()
				.filter(e -> e.salary >= 50000)
				.forEach(e -> System.out.println(e.name + " - " + e.age));


	}
}

class Example {
	public static void main(String[] args) {
		List<String> javacourses = Arrays.asList("core java", "adv java", "springboot","core java","java 8","springboot");

//		javacourses.stream()
//				.distinct()
//				.skip(3)
//				.limit(3)
//				.forEach(n -> System.out.println(n));


//		List<String> uicourses = Arrays.asList("html", "css", "bs", "js");

//		javacourses.stream();
//		uicourses.stream();

//		List<List<String>> k = Arrays.asList(javacourses,uicourses);
/*
		Stream<List<String>> s = k.stream();
		Stream<String> s1 = s.flatMap(n -> n.stream());

		s1.forEach(n -> System.out.println(n));

 */
//		k.stream()
//				.flatMap(n -> n.stream())
//				.forEach(n -> System.out.println(n));

		Person1 p1 = new Person1("John", "USA");
		Person1 p2 = new Person1("Steve", "JAPAN");
		Person1 p3 = new Person1("Ashok", "INDIA");
		Person1 p4 = new Person1("Ching", "CHINA");
		Person1 p5 = new Person1("Susee", "INDIA");

		// anyMatch() , allMatch() , noneMatch()
		List<Person1> persons = Arrays.asList(p1, p2, p3, p4,p5);

//		boolean s1 = persons.stream().anyMatch(p -> p.country.equals("INDIA"));
//		System.out.println("Any one India : " + s1);
//
//		boolean s2 = persons.stream().noneMatch(p -> p.country.equals("INDIA"));
//		System.out.println("No Persons from Mexico ? :: " + s2);
//
//		boolean s3 = persons.stream().allMatch(p -> p.country.equals("INDIA"));
//		System.out.println("Any one India : " + s1);

		List<Person1> indians = persons.stream()
				.filter(n -> n.country.equals("INDIA"))
				.collect(Collectors.toList());

		List<String> names = persons.stream()
						.filter(n -> n.country.equals("INDIA"))
								.map(n -> n.name)
										.collect(Collectors.toList());

		System.out.println("Indians : " + indians);
		System.out.println("Names  : " + names);

	}
}

class Person1 {

	String name;
	String country;

	public Person1(String name, String country) {
		this.name = name;
		this.country = country;
	}

	@Override
	public String toString() {
		return "Person1{" +
				"name='" + name + '\'' +
				", country='" + country + '\'' +
				'}';
	}
}

class StreamExample {
	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Robert", 26500.00);
		Employee e2 = new Employee(2, "Abraham", 46500.00);
		Employee e3 = new Employee(3, "Ching", 36500.00);
		Employee e4 = new Employee(4, "David", 16500.00);
		Employee e5 = new Employee(5, "Cathy", 25500.00);

		List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

		Optional<Employee> max = list.stream()
				.collect(Collectors.maxBy(Comparator.comparing(n -> n.getSalary())));

		System.out.println("Max Salary :: " + max.get().getSalary());

		Optional<Employee> min = list.stream()
				.collect(Collectors.minBy(Comparator.comparing(e -> e.getSalary())));

		System.out.println("Min Salary :: " + min.get().getSalary());

		Double avgSalary = list.stream().collect(Collectors.averagingDouble(e -> e.getSalary()));
		System.out.println(avgSalary);
	}
}

class Stream1 {
	public static void main(String[] args) {
		Person1 p1 = new Person1("John", "USA");
		Person1 p2 = new Person1("Steve", "JAPAN");
		Person1 p3 = new Person1("Ashok", "INDIA");
		Person1 p4 = new Person1("Ching", "CHINA");
		Person1 p5 = new Person1("Susee", "INDIA");

		List<Person1> persons = Arrays.asList(p1, p2, p3, p4,p5);

		Map<String, List<Person1>> m = persons.stream()
				.collect(Collectors.groupingBy(e -> e.country));

		System.out.println(m);
	}
}

class ParallelStreamDemo {
	public static void main(String[] args) {
//		Stream<Integer> ss = Stream.of(1, 2, 3, 4);
//		ss.forEach(n -> System.out.println(n + " :: " + Thread.currentThread()));

//		Stream<Integer> ps = Stream.of(1, 2, 3, 4);
//		ps.parallel().forEach(n -> System.out.println(n + " :: " + Thread.currentThread()));

		List<String> names = Arrays.asList("sachin", "sehwag", "dhoni");

		Spliterator<String> spliterator = names.stream().spliterator();

		spliterator.forEachRemaining(n -> System.out.println(n));
	}
}