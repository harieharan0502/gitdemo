package leapyear;

public class LeapYearCal {

	public static void main(String[] args) {
		int year=2004;
		if (year%400==0) {
			System.out.println("this is an leap year");
		}else if(year%100==0) {
			System.out.println("this is not a leap year");
		}else if (year%4==0) {
			System.out.println("this is an leap year");
		}else {
			System.out.println("this is not an leap year");
		}
	}
}
