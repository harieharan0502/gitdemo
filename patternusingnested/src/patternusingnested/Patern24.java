package patternusingnested;

public class Patern24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n = 5;

	        for (int i = 0; i < n; i++) {

	         
	            for (int space = 0; space < n - i; space++) {
	                System.out.print("  ");
	            }

	            int number = 1;

	           
	            for (int j = 0; j <= i; j++) {
	                System.out.print(number + "   ");
	                number = number * (i - j) / (j + 1);
	            }

	            System.out.println();
	        }
	}

}
