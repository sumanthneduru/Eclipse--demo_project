package com.demo;

class Motor {
	public void run() {
		System.out.println("Run in motor");
	}
}

class Car extends Motor{
	@Override
	public void run() {
		System.out.println("Run in Car");
	}
}

public class MethodOverLoadingAndRiding {
	public static int add(int i, int j) {
		return i+j;
	}
	public static int add(int i, int j, int k) {
		return i+j+k;
	}
	public static void main(String[] args) {
		int twoSum = add(1,2);
		int tripleSum = add(1,2,3);
		System.out.println("Sum of two nums : " + twoSum);
		System.out.println("Sum of three nums: " + tripleSum);
		
		Motor moto = new Motor();
		moto.run();
		
		moto = new Car();
		moto.run();
		
		try {
			int div = 10 / 0;			
		} catch(ArithmeticException e) {
			System.out.println("Exception is handled");
		} 
		
		
	}
}
