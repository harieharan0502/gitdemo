package encapsulationProblems;

import java.io.ObjectInputStream.GetField;

public class BankDetails {
private String accountNum;
private double balance;

public String getAccountNum() {
	return accountNum;
}
public void setAccountNum(String accountNum) {
	this.accountNum = accountNum;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance = balance;
}
public  void depositAmt() {
	System.out.println("Deposited amount:");
}

}
