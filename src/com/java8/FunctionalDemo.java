package com.java8;

//@FunctionalInterface
//interface A {
//	void show1();
//	void show2();
//}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

class PredicateDemo {
	public static void main(String[] args) {

//		Predicate<Integer> p1 = new Predicate(){
//			@Override
//			public boolean test(Object o) {
//				if(o.equals(12)){
//					return true;
//				}else{
//					return false;
//				}
//			}
//		};

		Predicate<Integer> p1 = n -> n > 10; // filter()
		System.out.println("Predicate : " + p1.test(13));
		System.out.println("Predicate : " + p1.test(5));

		BiPredicate<String,Integer> c = (username,password) -> {
			if(username.equals("admin") && password == 12345){
				return true;
			}else {
				return false;
			}
		};

		System.out.println("BiPredicate : " + c.test("susee",23456));
		System.out.println("BiPredicate : " + c.test("admin",12345));

		String[ ]  names = {"Anushka", "Anupama", "Deepika", "Kajol", "Sunny" };

		Predicate<String> check = name -> name.startsWith("A");

		for(String name : names){
			if(check.test(name)){
				System.out.println(name);
			}
		}

	}
}

class Person {
	String name;
	int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person{" +
				"name='" + name + '\'' +
				", age=" + age +
				'}';
	}
}

// Predicate Joining

class UniqEmployee {

	String name;
	String location;
	String dept;

	UniqEmployee(String name, String location, String dept) {
		this.name = name;
		this.location = location;
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "UniqEmployee{" +
				"name='" + name + '\'' +
				", location='" + location + '\'' +
				", dept='" + dept + '\'' +
				'}';
	}

	public static void main(String[] args) {

		UniqEmployee e1 = new UniqEmployee("Anil", "Chennai", "DevOps");
		UniqEmployee e2 = new UniqEmployee("Rani", "Pune", "Networking");
		UniqEmployee e3 = new UniqEmployee("Ashok", "Hyd", "DB");
		UniqEmployee e4 = new UniqEmployee("Ganesh", "Hyd", "DB");
		UniqEmployee e5 = new UniqEmployee("Susee", "Hyd", "DevOps");

		List<UniqEmployee> k = Arrays.asList(e1,e2,e3,e4);

		Predicate<UniqEmployee> p1 = e -> e.location.equals("Hyd");
		Predicate<UniqEmployee> p2 = e -> e.dept.equals("DB");
		Predicate<UniqEmployee> p3 = e -> e.name.startsWith("A");

		Predicate<UniqEmployee> join = p1.and(p2).or(p3);

		for(UniqEmployee u : k){
			if(join.test(u)){
				System.out.println(u);
			}
		}

	}
}

public class FunctionalDemo {
	public static void main(String[] args) {

		Person p1 = new Person("Arun",23);
		Person p2 = new Person("Jeeva",16);
		Person p3 = new Person("Suseendar",22);

		List<Person> al = Arrays.asList(p1,p2,p3);

		Predicate<Person> check = p -> p.age >= 18;

		for(Person p : al){
			if(check.test(p)){
				System.out.println(p);
			}
		}

	}
}
