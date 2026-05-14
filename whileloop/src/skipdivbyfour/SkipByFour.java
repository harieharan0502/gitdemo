package skipdivbyfour;

import java.util.Scanner;

public class SkipByFour {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the ending value:");
		int val=sc.nextInt();
		
		int i=1;
		do {
			{
				if(i%4 !=0) {
					System.out.println(i);
				}
				i++;
			}
		}
		while(i<=val) ;
	}
}
