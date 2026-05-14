package countdigit;

import java.util.Scanner;

public class CountDigitWhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num which you want to count the digits in it:");
		int num=sc.nextInt();
		int count=0;
		int i=1;
		while(num>i) {
			num=num/10;
				count++;
			
		}
		i++;
		System.out.println(count);
	}
}
