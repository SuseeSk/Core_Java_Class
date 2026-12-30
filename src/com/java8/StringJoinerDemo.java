package com.java8;

import java.util.StringJoiner;

public class StringJoinerDemo {
	public static void main(String[] args) {

//		StringJoiner s1 = new StringJoiner(" | ");
		StringJoiner s1 = new StringJoiner(" | " , " [ " , " ]");
		s1.add("Suseeendar");
		s1.add("Java Developer");
		s1.add("3 Years of Experience");

		System.out.println(s1);

	}
}
