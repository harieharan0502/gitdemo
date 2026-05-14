package dowhileeven;

import java.util.Scanner;

public class PRimeNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num to find whether it is prime:");
		int num=sc.nextInt();
		int i=1;
		
		int count=0;
		do {
			if(num%i==0) {
				count++;
			}
			i++;
		}
		while(i<=num);
		if(count==2) {
			System.out.println("It  is a prime number");
		}else {
			System.out.println("It is not a prime number.");
		}
	}
}
