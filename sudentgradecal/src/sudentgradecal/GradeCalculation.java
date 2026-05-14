package sudentgradecal;

public class GradeCalculation {

	public static void main(String[] args) {
		int mark=39;
		if(mark>=90) {
			System.out.println("You have secured 'A' grade");
		}else if((mark>=75)&&(mark<=89)){
			System.out.println("You have secured 'B' grade");
		}else if ((mark>=60)&&(mark<=74)) {
			System.out.println("You have secured 'C' grade");
		}else if ((mark>=40)&&(mark<=59)) {
			System.out.println("You have secured 'D' grade");
		}else {
			System.out.println("You have been FAILED in the examination");
		}
	}
}
