package encapsulationProblems;

public class GunStoreDetails {

	public static void main(String[] args) {
		GunStore G=new GunStore();
		G.setProductId(522);
		G.setProductName("M14-V5");
		G.setProductPrice(250000);
		System.out.println("Product id:"+G.getProductId());
		System.out.println("Product name:"+G.getProductName());
		System.out.println("Product price:"+G.getProductPrice());
		
	}

}
