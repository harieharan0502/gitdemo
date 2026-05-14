package hotelProgram;

public class MannaaMess extends SaravanaBavan {
	
	public void hotelName() {
		System.out.println("HOTEL MANNAA MESS ~ feel like middle of madurai town");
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
		System.out.println("Non-veg Meals");
		System.out.println("Special Kongu meals");
		System.out.println("Dindugal briyani");
		System.out.println("Madras style briyani");
		System.out.println("Special mutton Briyani");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void night() {
		System.out.println("Menu-Dinner items (4.00PM to 11.00PM)");
		System.out.println("Idly");
		System.out.println("Dosa varaities");
		System.out.println("All mutton spare parts");
		System.out.println("Chola puri");
		System.out.println("All Chinese items");
		System.out.println("Fried rice & Noodles varaieties");
		System.out.println(" ");
	}
	public void specialDish() {
		System.out.println("Our today's singanture dish - Vengaaya kari !!");
	}
	public static void main(String[] args) {
		MannaaMess m=new MannaaMess();
		m.hotelName();
		m.morning();
		m.afternoon();
		m.night();
		m.specialDish();
		

	}

}
