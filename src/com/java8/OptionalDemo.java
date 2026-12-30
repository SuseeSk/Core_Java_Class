package com.java8;

import java.util.Optional;
import java.util.Scanner;

class User {

	// without optional
	public String getUsernameById(Integer id){
		if(id == 101){
			return "Arun";
		} else if (id == 102) {
			return "Suseendar";
		} else if (id == 105) {
			return "Jeeva";
		}else {
			return null;
		}
	}

	// with optional
	public Optional<String> getUsername(Integer id){
		String name = null;
		if(id == 101){
			return Optional.of("Arun");
		} else if (id == 102) {
			return Optional.of("Susee");
		} else if (id == 105) {
			return Optional.of("Jeeva");
		}
		return Optional.ofNullable(name);
	}

}

public class OptionalDemo {
	public static void main(String[] args) {

//		String s = null;
//		if(s != null)
//		   System.out.println(s.toUpperCase());

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter User ID");
		int userId = sc.nextInt();

		User u = new User();
		/*String name = u.getUsernameById(userId);
		String msg = name.toUpperCase() + " , Hello";
		System.out.println(msg); */

		Optional<String> username = u.getUsername(userId);

//		if(username.isPresent()){
//			String name = username.get();
//			System.out.println(name + ", Hello");
//		}else{
//			System.out.println("No Data found");
//		}

		System.out.println(username.get());

	}
}
