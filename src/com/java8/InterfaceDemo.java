package com.java8;

interface Vehicle{

    void startVehicle();
    // public abstract void startVehicle();

    default void fuelType(){
        System.out.println("Petrol...");
    }

    static void stopVehicle(){
        System.out.println("Vehicle Stopped...");
    }
}

class Car implements Vehicle{
    public void startVehicle(){
        System.out.println("Vehicle started by using Car");
    }
}
class Bike implements Vehicle{
    public void startVehicle(){
        System.out.println("Vehicle started by using Bike");
    }
}
class Bus implements Vehicle{
    public void startVehicle(){
        System.out.println("Vehicle started by using Bus");
    }
    public void fuelType(){
        System.out.println("Diesel...");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();
        Bus b1 = new Bus();

        c.startVehicle();
        c.fuelType();

        b.startVehicle();
        b.fuelType();

        b1.startVehicle();
        b1.fuelType();

        Vehicle.stopVehicle();
    }
}