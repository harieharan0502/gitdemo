package perfectwhile;

import java.util.Scanner;

public class PerfectNumWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int i = 1;
        int sum = 0;

        while (i < num) {
            if (num % i == 0) {
                sum = sum + i;
            }
            i++;
        }

        if (sum == num) {
            System.out.println(num + " is a Perfect Number");
        } else {
            System.out.println(num + " is NOT a Perfect Number");
        }
	}
}
