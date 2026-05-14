package greetings;

public class Greetings {

	public static void main(String[] args) {
		int time =25;
		if(time<=5 && time>=11) {
			System.out.println("Good Morning..!");
		}else if(time>=12 && time<=16) {
			System.out.println("Good Afternoon..!");
		}else if(time>=17 && time<=20) {
			System.out.println("Good Evening..!");
		}else if((time>=21 && time<=24) || (time>=1 && time<=4)) {
			System.out.println("Good Night..!");
		}else {
			System.out.println("Enter valid input..!");
		}
	}
}
