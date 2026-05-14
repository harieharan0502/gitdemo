package nestedlopps;

import java.util.Scanner;

public class AmmstrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num:");
		int num1=sc.nextInt();
		int count=0;
		int sum=0;
		int num2=num1;
		int num3=num1;
		
		while(num1>0) {
		count++;
		num1=num1/10;
		}
		while(num2>0){
			int product=1;
			int rem=num2%10;
			for(int i=1;i<=count;i++) {
				product=product*rem;
			}
			sum=sum+product;
			num2=num2/10;
		}
		if(sum==num3) {
			System.out.println("Armstrong number");
		}else {
			System.out.println("Not a Armstrong number");
		}
	}
}
