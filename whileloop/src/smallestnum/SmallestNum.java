package smallestnum;

import java.util.Scanner;

public class SmallestNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number 1");
		int num1 = sc.nextInt();
		System.out.println("Enter the number 2");
		int num2=sc.nextInt();
		int i = num1;
		int smallest = num1;

        while (i <= num2) {
            if (i < smallest) {
                smallest = i;
            }
            i++;
        }

        System.out.println("Smallest number is: " + smallest);

	}

}
