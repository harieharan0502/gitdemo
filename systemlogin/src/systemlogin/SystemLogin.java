package systemlogin;

public class SystemLogin {

	public static void main(String[] args) {
		String uname="Hari";
		int pass=6385;
		if ((uname=="Hari")&&(pass==6385)) {
			System.out.println("Login successful");
		}else if((uname=="Hari")||(pass==6385)) {
			System.out.println("Enter the correct username and password");
		}else {
			System.out.println("Login Failed");
		}
	}
}
