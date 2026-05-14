package hotelProgram;

public class Zaitoon extends MannaaMess{

	public void hotelName() {
		System.out.println("ZAITOON ~ feel luxaury in every bite..");
	}
	public void morning() {
		System.out.println("Menu-Breakfast items (06.00AM to 11.00AM");
		System.out.println("Healthy bowl");
		System.out.println("French toast");
		System.out.println("South indian platter");
		System.out.println("Protien packers");
		System.out.println(" ");
	}
	public void afternoon() {
		System.out.println("Menu-Lunch options (11.30AM to 4.00PM)");
		System.out.println("South indian platter");
		System.out.println("Non-veg Meals");
		System.out.println("Special Hydrabad meals");
		System.out.println("Dindugal briyani");
		System.out.println("Wedding style briyani");
		System.out.println("Zaitoon's Special mutton Briyani");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void night() {
		System.out.println("Menu-Dinner items (4.00PM to 11.00PM)");
		System.out.println("Idly");
		System.out.println("Dosa varaities");
		System.out.println("North indian dinner platter");
		System.out.println("Chola puri");
		System.out.println("All Chinese items");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void specialDish() {
		System.out.println("Our today's special - Zaitoon's Iftar box!!");

}
	public static void main(String[] args) {
		Zaitoon z=new Zaitoon();
		z.hotelName();
		z.morning();
		z.afternoon();
		z.night();
		z.specialDish();

}
}