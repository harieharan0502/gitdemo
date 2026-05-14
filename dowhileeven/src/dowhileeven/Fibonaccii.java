package dowhileeven;

import java.util.Scanner;

public class Fibonaccii {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=1;
		int a=0;
		int b=1;
		do {
			System.out.println(a);
			int c=a+b;
		    a=b;
			b=c;
			i++;
		}
		while(i<=10);
	}

}
