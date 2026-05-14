package nestedbonus;

public class BonusCalculation {

	public static void main(String[] args) {
		int workExperience=2;
		int rating=1;
		int salary=45000;
		
		if(workExperience>2 && rating>3) {
			System.out.println("Hi,You are eliglible for getting bonus");
			if(workExperience>2 && workExperience<5 && rating>3 &&  rating <5 ){
			int bonus=salary*2/100;
			System.out.println("You  salary after adding bonus value is: "+ (bonus+salary));
		}else if(workExperience>5 && workExperience<10 && rating>5 &&  rating <=7 ) {
			int bonus=salary*5/100;
			System.out.println("You  salary after adding bonus value is: "+ (bonus+salary));
		}else if(workExperience>10 &&  rating >8) {
			int bonus=salary*20/100;
			System.out.println("You  salary after adding bonus value is: "+ (bonus+salary));
		}
		}else {
			if(workExperience<5 && rating>=9) {
				int bonus=salary*5/100;
				System.out.println("You will only get rating based bonus 5%  which your salary is :"+(bonus+salary));
		}else {
			System.out.println("You are not eligible for getting any bonus!");
		}
	}
}
}

