package collectionFramework;

import java.util.ArrayList;

public class ArrayList7 {

	public static void main(String[] args) {
		ArrayList<Long> a = new ArrayList<>();

		a.add(100L);
		a.add(200L);
		a.add(300L);

		System.out.println(a);

		// Is Empty methid
		System.out.println(a.isEmpty());
	}

}
