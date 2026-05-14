package classesandobject;

public class EmployeeData {

	String companyName="TCS";
	String empName;
	int empId;
	int empSalary;
	int pf;
	int takeHome;
	int bonus;
	int workPeriod;
	
	public  void salaryCal() {
		takeHome=empSalary-pf;
		System.out.println("The take home salary amount is: "+takeHome);
	}
	public void bonusCalculation() {
		if(workPeriod<1) {
			System.out.println("You are not eligible for getting bonus");
		}else if((workPeriod>=1)&&(workPeriod<4)) {
			int bonus=takeHome*5/100;
			System.out.println("You will get 5% bonus and your this month salary will be:"+(takeHome+bonus));
		}else if((workPeriod>=4)&&(workPeriod<10)) {
			int bonus=takeHome*10/100;
			System.out.println("You will get 10% bonus and your this month salary will be:"+(takeHome+bonus));
		}else if(workPeriod>=10){
			int bonus=takeHome*20/100;
			System.out.println("You will get 20% bonus and your this month salary will be:"+(takeHome+bonus));
		}else {
			System.out.println("Please enter valid employee details");
		}
	}
	public void pirntDetails() {
		System.out.println("Company name:"+companyName);
		System.out.println("Employee's name:"+empName);
		System.out.println("Employee Id No:"+empId);
		System.out.println("Employee's salary:"+empSalary);
		System.out.println("PF deduction:"+pf);
		System.out.println("Years of working:"+workPeriod);
		salaryCal();
		bonusCalculation();
		System.out.println(" ");
	}
	public static void main(String[] args) {
	
		EmployeeData empCal=new EmployeeData();
		empCal.empName="Raja";
		empCal.empId=2000;
		empCal.empSalary=75000;
		empCal.pf=4500;
		empCal.workPeriod=10;
		empCal.pirntDetails();
		
}
}
