package nestedvoter;

public class VoterEligibility {

	public static void main(String[] args) {
		int age=17;
		String citizenship="Indian";
		if(age>=18) {
			if(citizenship=="Indian") {
				System.out.println("You are eligible for voting !");
			}else {
				System.out.println("You are not eligible for voting in india because of different citizenship ;");
			}
		}else {
			System.out.println("You are not eligible for voting because of your age.. The eligible voting age is above 18 !");
		}
	}
}
