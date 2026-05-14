package salarybonus;

public class SalaryBonus {

	public static void main(String[] args) {
		int salary=15000;
		double workperiod=15;
		
		if(workperiod<1) {
			System.out.println("You are not eligible for getting bonus");
		}else if((workperiod>=1)&&(workperiod<4)) {
			int bonus=salary*5/100;
			System.out.println("You will get 5% bonus and your this month salary will be:"+(salary+bonus));
		}else if((workperiod>=4)&&(workperiod<10)) {
			int bonus=salary*10/100;
			System.out.println("You will get 10% bonus and your this month salary will be:"+(salary+bonus));
		}else if(workperiod>=10){
			int bonus=salary*20/100;
			System.out.println("You will get 20% bonus and your this month salary will be:"+(salary+bonus));
		}else {
			System.out.println("Please enter valid employee details");
		}
	}
}
