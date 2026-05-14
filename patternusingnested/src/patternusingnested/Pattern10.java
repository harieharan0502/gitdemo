package patternusingnested;

import java.util.Scanner;

public class Pattern10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of rows: ");
	        int n = sc.nextInt();

	        
	        for (int i = 1; i <= n; i++) {

	            
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }

	            
	            for (int j = 1; j <= 2 * (n - i); j++) {
	                System.out.print("  ");
	            }

	            
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }

	            System.out.println();
	        }

	        // Lower half
	        for (int i = n; i >= 1; i--) {

	            // Left stars
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }

	            // Spaces
	            for (int j = 1; j <= 2 * (n - i); j++) {
	                System.out.print("  ");
	            }

	            // Right stars
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }

	            System.out.println();
	        }
	}

}
