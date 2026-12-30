package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerDemo {
	public static void main(String[] args) {
		Consumer<String> c = n -> System.out.println(n + " , Good evening");

		c.accept("Suseendar");
		c.accept("Jeeva");

		BiConsumer<String,Integer> biConsumer = (name,age) -> System.out.println("Name : " + name + ", Age : " + age);

		biConsumer.accept("Suseendar",22);

		List<Integer> k = Arrays.asList(10,20,40,50,60,70);

		k.forEach(n -> System.out.println(n)); // consumer();
	}
}
