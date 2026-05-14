package largestnum;

import java.util.Scanner;

public class LargestNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number 1");
		int num1 = sc.nextInt();
		System.out.println("Enter the number 2");
		int num2=sc.nextInt();
		int i = num1;
        int largest = num1;

        while (i <= num2) {
            if (i > largest) {
                largest = i;
            }
            i++;
        }

        System.out.println("Largest number is: " + largest);

	}
}
