package collectionFramework;

import java.util.ArrayList;

public class ArrayList3 {

	public static void main(String[] args) {
		ArrayList<Double> a = new ArrayList<>();

		a.add(1.1);
		a.add(2.2);
		a.add(3.3);

		System.out.println(a);

		// different method
		a.set(1, 9.9);
		System.out.println(a);
	}

	}
	