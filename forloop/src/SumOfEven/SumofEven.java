package SumOfEven;

public class SumofEven {

	public static void main(String[] args) {
		int sum=0;
		for (int i = 25; i >= 1; i--) {
            if (i % 2 == 0) {   // check even
                sum += i;
            }
        }

        System.out.println("Sum of even numbers from 1 to 25 is: " + sum);
	}
}
