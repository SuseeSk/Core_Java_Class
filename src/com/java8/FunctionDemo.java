package com.java8;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FunctionDemo {
	public static void main(String[] args) {
		Function<String,Integer> f = n -> n.length(); // map()

		System.out.println(f.apply("Suseendar"));
		System.out.println(f.apply("Jeeva"));

		BiFunction<Integer,Integer,Integer> mul = (n1,n2) -> n1*n2;

		System.out.println(mul.apply(45,56));
	}
}
