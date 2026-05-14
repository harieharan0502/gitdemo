package multiplicationtable;

import java.util.Scanner;

public class Multiplicationtable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the table you want to create multiplication table:");
		int table=sc.nextInt();
		 for(int i=1;i<=10;i++) {
			 System.out.println(table*i);
		 }
		
	}

}
