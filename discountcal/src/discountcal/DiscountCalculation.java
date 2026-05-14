package discountcal;

public class DiscountCalculation {

	public static void main(String[] args) {
		int totalamt=10999;
		if(totalamt<2000) {
			System.out.println("Sorry! you don't get any discounts");
		}else if((totalamt>=2000)&&(totalamt<5000)) {
			int discount=totalamt*5/100;
			System.out.println("You will get 5% discount and your total bill amount is:"+(totalamt-discount));
		}else if((totalamt>=5000)&&(totalamt<10000)) {
			int discount=totalamt*15/100;
			System.out.println("You will get 15% discount and your total bill amount is:"+(totalamt-discount));
		}else if(totalamt>=10000) {
			int discount=totalamt*25/100; 
			System.out.println("You will get 25% discount and your total bill amount is:"+(totalamt-discount));
		}else
			System.out.println("sorry no purchase details found!");
			
	}
}
