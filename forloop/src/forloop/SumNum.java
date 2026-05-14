package forloop;

import java.util.Scanner;

public class SumNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value from 1 to 50 which you want to sum between 50:");
		int value=sc.nextInt();
		int sum=0;
		if(value>=1 && value<=50) {
			for(int i=value;i<=50;i++) {
				sum=sum+i; 
			}
			System.out.println("The result is:"+sum);
		}else {
			System.out.println("Enter valid numbers");
		}
	}

}
