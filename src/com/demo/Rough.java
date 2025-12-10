package com.demo;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.security.auth.login.AccountException;

//class fruit {
//	String name;
//	public fruit() {
//		// TODO Auto-generated constructor stub
//	}
//	public fruit(String name) {
//		super();
//		this.name = name;
//	}
//	@Override
//	public String toString() {
//		// TODO Auto-generated method stub
//		return name;
//	}
//	@Override
//	public boolean equals(Object obj) {
//		// TODO Auto-generated method stub
//		fruit ref = (fruit) obj;
//		if(name.equals(ref.name)) {
//			return true;
//		}
//		return false;
//	}
//	@Override
//	public int hashCode() {
//		// TODO Auto-generated method stub
//		return Objects.hash(name);
//	}
//}
public class Rough {

	public static void main(String[] args)  {

////		fruit f = new fruit("Mango");
////		fruit f2 = new fruit("Mango");
////		if(f.equals(f2)) {
////			System.out.println("Equal");
////		} else {
////			System.out.println("Not Equal");
////		}
//////		TreeSet<fruit> hs = new TreeSet<fruit>();
////		Set hs = new HashSet();
////		
////		hs.add(f);
////		hs.add(f2);
////		System.out.println(hs);
////		Collections.disjoint(hs, hs);
//		CopyOnWriteArrayList al = new  CopyOnWriteArrayList();
//		al.add(100);
//		al.add(200);
//		al.add(300);
//		al.add(400);
//		al.add(500);
//		
////		for (int i = 0; i < al.size(); i++) {
////			System.out.println(al.get(i));
////			al.add(99);
////			
////		}
//		
//		Iterator itr = al.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//			al.add(99);
//		}
//		System.out.println(al);
//		
//		String str = new String("Ram");
//		System.out.println(Integer.toHexString(System.identityHashCode(str)));
//		str = "Sam";
//		System.out.println(Integer.toHexString(System.identityHashCode(str)));
//		
//		String[] sr = {"1","2","4","3","5"};
//		
//		
//		
//		
//		Scanner sc = new Scanner(System.in);
//		
//			int[] arr = new int[5];	
//			for (int i = 0; i < arr.length; i++) {
//				arr[i] = sc.nextInt();
//			}
//			for (int i : arr) {
//				System.out.println(i);
//			}
//		
//		System.out.println("Exited");
//		
//		
//		
//		try {
//			int a = 10 / 0;
//		} catch(ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException | NegativeArraySizeException| ClassCastException e) {
//			
//		}
//		catch (Exception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//			System.out.println(e.getMessage());
//			System.out.println(e.toString());
//			System.out.println(e.getStackTrace());
//		}

//		System.out.println("Main Started");	
//		new Rough().display1();			
//		System.out.println("Main Ended");

//		System.out.println("Main started");
//		display();
//		System.out.println("Main ended");

//		Scanner sc = new Scanner(System.in);
//		try {
//			System.out.println("Enter first number");
//			int a = sc.nextInt();
//			System.out.println("Enter second number");
//			int b = sc.nextInt();
//			add(a,b);
//			mul(a,b);
//			div(a,b);
//		} catch(Exception e) {
//			System.out.println("Invalid: " + e.getMessage());
//		}

//		System.out.println("Started");
//		try {
//			demo();
//		} catch(Error e) {
//			System.out.println("Error catched");
//		}
//		System.out.println("Ended");

		

//			try {
//				dem();
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				System.out.println(e.getMessage());
//			}
//		

//		System.out.println("Main Started");
//		try {
//			System.out.println("Try block start");
//			int i = 10 / 2;
//			System.out.println("Try block end");
//		} catch (Exception e) {
//			// TODO: handle exception
//			System.out.println("Catch block");
//		} finally {
//			System.out.println("Finally block");
//		}
//		System.out.println("Main Ended");
		
	
//		
		String s = "div";
		s.indexOf('y');
		s.contains("o");
	}
	
	
	
//	static void dem() throws IOException  {
////		try {
////			System.out.println("Hi");
//			throw new IOException();
//		} catch (ArithmeticException e) {
//			System.out.println("Handled");
//			throw e;
//
//		}
//
//	}
//	static void demo() {
//		demo();
//	}
//	
//	static void add(int a, int b) {
//		try {
//			System.out.println("Addition("+ a + "," + b + "): " + (a + b));
//		} catch(Exception e) {
//			System.out.println("Can't perform Addition: " + e.getMessage());
//		}
//	}
//	static void mul(int a, int b) {
//		try {
//			System.out.println("Multiplication("+ a + "," + b + "): " + (a * b));
//		} catch(Exception e) {
//			System.out.println("Can't perform Multiplication: " + e.getMessage());
//		}
//	}
//	static void div(int a, int b) {
//		try {
//			System.out.println("Division("+ a + "," + b + "): " + (a / b));
//		} catch(Exception e) {
//			System.out.println("Can't perform Division: " + e.getMessage());
//		}
//}
//	static int i = 0;
//	static void display() {
//		System.out.println("Display started " + i++);
//		try {
//			display();			
//		} catch (Error e) {
//			System.out.println(e.getMessage());
//		}
//	}
//
//	void display1() {
//		System.out.println("display1 Started");
//		try {
//			display2();			
//		} catch(Exception e) {
//			System.out.println("Can't perform: " + e.getMessage() + " in d1");
//		}
//		System.out.println("display1 Ended");
//	}
//	void display2() throws Exception {  		// warning for the throw e in display2() try{}
//		System.out.println("display2 Started");
//		Scanner sc = new Scanner(System.in);
//		try {
//			int a = sc.nextInt();
//			int b = sc.nextInt();
//			int res = a/b;
//			System.out.println(a + " / " + b + " = " + res);
//		} catch(Exception e) {
//			System.out.println("Can't perform: " + e.getMessage() + " in d2");
//			throw e;
//		}
//		finally {			//without finally "Display2 Ended will not executed because in catch we're performing (throw e)"
//			System.out.println("display2 Ended");			
//		}
//	}

}





