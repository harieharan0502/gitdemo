package ternarycompare;

public class CompareThreeNum {

	public static void main(String[] args) {
		int p=55;
		int q=56;
		int r=57;
		int largest = (p > q)? (p > r ? p : r): (q > r ? q : r);

System.out.println("Largest number is: " + largest);
	}
}
