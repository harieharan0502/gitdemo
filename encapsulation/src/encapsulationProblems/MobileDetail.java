package encapsulationProblems;

public class MobileDetail extends Mobile{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MobileDetail m=new MobileDetail();
		m.setBrand("Brand name:NOTHING");
		m.setModel("Model name:PHONE 2");
		m.setPrice(42000);
		System.out.println(m.getBrand());
		System.out.println(m.getModel());
		System.out.println(m.getPrice());
	}

}
