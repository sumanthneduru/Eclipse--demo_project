package com.demo;

public class Mani {
	public static void main(String[] args) {
		de();
	}
	static void de() {
		try {
			int i = 10 / 0;
		} catch (ArithmeticException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}
}

