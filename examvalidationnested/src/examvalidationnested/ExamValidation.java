package examvalidationnested;

public class ExamValidation {

	public static void main(String[] args) {
		int attendence=75;
		int internal=50;
		if(attendence>=75) {
			if(internal>50) {
				System.out.println("You are eligible to write the examination !");
			}else{
				System.out.println("Sorry,you are not eligible for writting the examination due to lack of internal assesment !");
			}
		}else {
			System.out.println("Sorry,You are not eligible for writting the examination !");
		}
	}
}
