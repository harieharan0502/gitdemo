package encapsulationProblems;


public class PrintDetails extends BankDetails {
//Extended method.. 
	
	static double deposit =5000.00;
		public static void main(String[] args) {
		PrintDetails b=new PrintDetails();
		b.setAccountNum("9500950045004500");
		b.setBalance(6500.23+ deposit);
		System.out.println("Account number:"+b.getAccountNum());
		System.out.println("Current Balance:"+b.getBalance());
		System.out.println("Balance after deposit:"+b.getBalance()+b.deposit);

	}

}
