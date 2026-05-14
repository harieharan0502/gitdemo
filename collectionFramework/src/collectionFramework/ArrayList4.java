package collectionFramework;

import java.util.ArrayList;

public class ArrayList4 {

	public static void main(String[] args) {
		ArrayList<Float> a = new ArrayList<>();

		a.add(1.2f);
		a.add(2.3f);
		a.add(3.4f);

		System.out.println(a);

		// remove method
		a.remove(1);
		System.out.println(a);

	}

}
