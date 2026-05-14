package fibonacci;

import java.util.Scanner;

public class FibbonacciSeries {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the strating value:");
//		int num1=sc.nextInt();
//		System.out.println("Enter the ending value:");
//		int num2=sc.nextInt();
//		int num3=0;
//		int i=1;
		
		int a=0;
		int b=1;
		int i=1;
		
		while(i<=10){
			System.out.println(a);
			int c=a+b;
			a=b;
			b=c;
			
			i++;
		}
	}

}
