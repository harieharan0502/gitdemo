package dowhileeven;

import java.util.Scanner;

public class PrintEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the ending value to find upto even:");
		int num=sc.nextInt();
		int i=1;
		do {
			if(i%2==0) {
			System.out.println(i);
			
			}
			i++;
		}
		while(i<=num);
		
	}

}	
