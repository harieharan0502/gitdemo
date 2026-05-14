package collectionFramework;

import java.util.ArrayList;

public class ArrayList5 {

	public static void main(String[] args) {

		ArrayList<Boolean> a = new ArrayList<>();

		a.add(true);
		a.add(false);
		a.add(true);

		System.out.println(a);

		// contains method
		System.out.println(a.contains(false));
	}

}
