package collectionFramework;

import java.util.ArrayList;

public class ArrayList9 {

	public static void main(String[] args) {
		ArrayList<Byte> a = new ArrayList<>();

		a.add((byte)1);
		a.add((byte)2);
		a.add((byte)3);

		System.out.println(a);

		// clear method
		a.clear();
		System.out.println(a);
	}

}
