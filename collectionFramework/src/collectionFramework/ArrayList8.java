package collectionFramework;

import java.util.ArrayList;

public class ArrayList8 {

	public static void main(String[] args) {
		ArrayList<Short> a = new ArrayList<>();

		a.add((short)10);
		a.add((short)20);
		a.add((short)30);

		System.out.println(a);

		// indexof method
		System.out.println(a.indexOf((short)20));
	}

}
