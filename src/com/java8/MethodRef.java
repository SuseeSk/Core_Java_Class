package com.java8;

import java.util.function.Supplier;

@FunctionalInterface
interface Demo {
	void show();
}

public class MethodRef {

	public void display(){
		System.out.println("Business logic");
	}

	public static void m1(){
		for(int i=1;i<=5;i++){
			System.out.println("Thread is running... " + i);
		}
	}

	MethodRef(){
		System.out.println("MethodRef Constructor");
	}

	public static void main(String[] args) {

		// instance method -> ob reference
		// static method -> class

//		MethodRef m = new MethodRef();

//		Supplier<MethodRef> s = () -> new MethodRef();

		Supplier<MethodRef> s = MethodRef::new;
//		System.out.println(s.get().hashCode());

//		MethodRef m1 = s.get();
//		m1.display();

//		Demo d = () -> m.display();

//		Demo d = m::display;
//		Demo d = MethodRef::display;
//		d.show();
//
//		Runnable r = MethodRef::m1;
//		Thread t1 = new Thread(r);
//		t1.start();

	}
}
