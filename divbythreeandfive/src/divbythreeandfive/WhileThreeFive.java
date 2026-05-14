package divbythreeandfive;

import java.util.Scanner;

public class WhileThreeFive {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter where to stop:");
		int val=sc.nextInt();
		
		int i=1;
		
		while(i<=val) {
			if(i%3==0 && i%5==0) {
				System.out.println(i);
			}
			i++;
		}
	}
}
