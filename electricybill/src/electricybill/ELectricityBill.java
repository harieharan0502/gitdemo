package electricybill;

public class ELectricityBill {

	public static void main(String[] args) {
		int units=333;
		if((units<=100) &&(units>0)){
			System.out.println("You will be charged 2rs per unit so your electricity bill is:"+units*2);
		}else if((units>=100)&&(units<=200)) {
			System.out.println("You will be charged 3rs per unit so your electricity bill is:"+units*3);
		}else if(units>=200) {
			System.out.println("You will be charged 5rs per unit so your electricity bill is:"+units*5);
		}else {
			System.out.println("Please check your meter readings..!");
		}
	}
}
