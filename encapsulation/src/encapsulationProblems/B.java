package encapsulationProblems;

public class B extends A {

	public static void main(String[] args) {
		B b=new B();
		b.setBrand("Lenovo");
		b.setRam(256);
		b.setPrice(55562.69);
		System.out.println(b.getBrand());
		System.out.println(b.getRam());
		System.out.println(b.getPrice());
		}
}
