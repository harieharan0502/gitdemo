package switchstatement;

import java.util.Scanner;

public class TrafficSignal {

	public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the signal color:");
	String color=sc.next();
	switch(color) {
	case "red":
		System.out.println("STOP");
		break;
	case "yellow":
		System.out.println("BE READY");
		break;
	case "green":
		System.out.println("GO");
		break;
	}
}
}
