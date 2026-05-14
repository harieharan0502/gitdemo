package hotelProgram;

public class SaravanaBavan extends BluePrint{
	
	public void hotelName() {
		System.out.println("HOTEL SRI SARAVANA BHAVAN ~ cooked and served with love>>>");
	}
	public void morning() {
		System.out.println("Menu-Tiffen items (06.00AM to 11.00AM");
		System.out.println("Idly");
		System.out.println("Dosa");
		System.out.println("Poori");
		System.out.println("Pongal");
		System.out.println("Vada");
		System.out.println(" ");
	}
	public void afternoon() {
		System.out.println("Menu-Lunch options (11.30AM to 4.00PM)");
		System.out.println("Meals");
		System.out.println("Special Andhra meals");
		System.out.println("Sambar rice");
		System.out.println("Curd rice");
		System.out.println("Veg Briyani");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void night() {
		System.out.println("Menu-Dinner items (4.00PM to 11.00PM)");
		System.out.println("Idly");
		System.out.println("Dosa varaities");
		System.out.println("Sambar idly");
		System.out.println("Chola puri");
		System.out.println("All Chinese items");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void specialDish() {
		System.out.println("Our today's singanture dish - Mexcian style masaal vada !!");
	}
	
	
	public static void main(String[] args) {
		SaravanaBavan s=new SaravanaBavan();
		s.hotelName();
		s.morning();
		s.afternoon();
		s.night();
		s.specialDish();

	}

}
