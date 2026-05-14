package exceptionHandling;

import java.util.Scanner;

public class ExceptionInJava {		
		int a;
		int b;
		int c;
		
		int arr[] = {1,2,3,4,5};
		
		
		// 1. Arithmetic Exception
		public void display() {
			
			try {
				a = 10;
				b = 0;
				
				c = a / b;   // error
				
				System.out.println(c);
				
			}catch(ArithmeticException e) {
				
				System.out.println("Arithmetic Error: " + e);
				
			}
			
			System.out.println("program ended 1");
		}
		
		
		
		// 2. Array Exception
		public void display2() {
			
			try {
				System.out.println(arr[7]);   // invalid index
				
			}catch(ArrayIndexOutOfBoundsException e) {
				
				System.out.println("Array Error: " + e);
				
			}
			
			System.out.println("program ended 2");
		}
		
		
		// 3. Loop mistake (Array)
		public void display3() {
			
			try {
				for(int i = 0; i <= arr.length; i++) {   // mistake
					System.out.println(arr[i]);
				}
				
			}catch(ArrayIndexOutOfBoundsException e) {
				
				System.out.println("Loop Error: " + e);
				
			}
			
			System.out.println("program ended 3");
		}
		// 4.User defined exception
		public void diplay4() {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter your account balance:");
			double balance=sc.nextDouble();
			
			try {
				if(balance<1000) {
					throw new MinimumBal("You account has lesser than 1000 ,keep minimum balance to avoid charges");
				}
				
			}catch(Exception e) {
				System.out.println(e);
			}
			System.out.println("Program 4 ended");
		}
		public class MinimumBal extends Exception{
			public MinimumBal(String s) {
				super(s);
			}
		}
		
		
		public static void main(String[] args) {
			
			ExceptionInJava ex = new ExceptionInJava();
			
			System.out.println("program start");
			
			ex.display();
			ex.display2();
			ex.display3();
			ex.diplay4();
		}
	}
	