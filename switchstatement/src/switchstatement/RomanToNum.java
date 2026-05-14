package switchstatement;

import java.util.Scanner;

public class RomanToNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Roman letter (I to V) Which you want to convert into number:");
		//Here am using String instead of Char because if we use Char we can't get value form II to IV 
		String romanNum=sc.next();
		switch(romanNum){
		case "I":
			System.out.println("1");
			break;
		case "II":
			System.out.println("2");
			break;
		case "III":
			System.out.println("3");
			break;
		case "IV":
			System.out.println("4");
			break;
		case "V":
			System.out.println("5");
			break;
			
		}
		
	}
}
