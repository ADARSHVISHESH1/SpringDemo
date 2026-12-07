package com.pack1;

public class Car implements Vehicle{
	@Override
	public void drive() {
		System.out.println("Car is driving");
	}
}

class Bike implements Vehicle{
	@Override
	public void drive() {
		System.out.println("bike is driving");
	}
}

interface Vehicle{
	void drive();
}
