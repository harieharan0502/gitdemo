package switchstatement;

import java.util.Scanner;

public class PassFailAbsent {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks:");
		int mark=sc.nextInt();
		switch(mark){
		case -1:
			System.out.println("you are absent on examnination");
			break;
			default:
			switch(mark/10) {
			case 10:
			case 9:
			case 8:
			case 7:
			case 6:
			case 5:
				System.out.println("you have passed the examination");
				break;
			case 4:
			case 3:
			case 2:
			case 1:
				System.out.println("you have failed the examination");
				break;
				default:
					System.out.println("Invalid marks");
			}
		
			
		}
	}
}
