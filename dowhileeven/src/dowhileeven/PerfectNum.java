package dowhileeven;

import java.util.Scanner;

public class PerfectNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num you want to check perfect:");
		int num=sc.nextInt();
		int i=1;
		int sum=0;
		do {
			if(num%i==0) {
				sum=sum+i;
			}
			i++;
		}
		while(i<=num/2);
		if(sum==num) {
			System.out.println("IT is a perfect number");
		}else {
			System.out.println("It is not a perfect num");
		}
	}

}
