package gradecalnested;

public class GradeCalculation {

	public static void main(String[] args) {
		int myMark=59;
		if(myMark>0 && myMark<=100) {
			if(myMark<50) {
				System.out.println("You have failed the examination");
			}if(myMark>=50) {
				if(myMark>=90) {
					System.out.println("You have secured A grade");
					System.out.println("Remarks: Distinction");
				}else if(myMark>75 && myMark<=89) {
					System.out.println("You have secured B grade");
					System.out.println("Remarks: Very good");
				}else if(myMark>60 && myMark<=74) {
					System.out.println("You have secured C grade");
					System.out.println("Remarks: Good");
				}else if(myMark>=50 && myMark<=59) {
					System.out.println("You have secured D grade");
					System.out.println("Remarks: Work hard");
				}
			}
		}else {
			System.out.println("Invalid marks");
		}
	}
}
