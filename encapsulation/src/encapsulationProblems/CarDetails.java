package encapsulationProblems;

public class CarDetails extends Car{

	public static void main(String[] args) {
		CarDetails c=new CarDetails();
		c.setCarName("Toyoto");
		c.setCarColor("White");
		c.setPrice(5000000);
		System.out.println(c.getCarName());
		System.out.println(c.getCarColor());
		System.out.println(c.getPrice());

	}

}
