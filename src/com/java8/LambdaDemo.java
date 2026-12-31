package com.java8;

interface Calculator{
    void add(int a,int b);
}

// sub class
// anonymous inner clas
// lambda expression -> anonymous inner class

public class LambdaDemo {
    public static void main(String[] args) {

        Calculator c = new Calculator()
		{
            @Override
            public void add(int a,int b)
			{
                System.out.println("Anonymous Result : " + (a+b));
            }
        };

        Calculator c1 = (a,b) ->
		{
            System.out.println("Lambda Result : " + (a+b));
        };

        c.add(10,20);
        c1.add(40,30);


    }
}

class Employee {
	private String name;
	private int empId;
	private double salary;

	public Employee(int empId,String name, double salary) {
		this.name = name;
		this.empId = empId;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

//	abstract int getSalary(Employee emp);
}

//class Lambda
//{
//
//	public static void main(String[] args)
//	{
//		Employee e1 = new Employee("Suseendar",1001,50000);
//		Employee e2 = new Employee("Suseendar",1001,50000);
//		Employee e3 = new Employee("Suseendar",1001,50000);
//	}
//}