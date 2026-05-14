package numcategory;

public class NumCategory {
public static void main(String[] args) {
	int num=25;
	if (num<=-1) {
		System.out.println("This is an negative number..");
	}else if(num==0) {
		System.out.println("You have entered zero..");
	}else if((num>=1) && (num<=100)){
		System.out.println("You have entered positive number..");
	}else {
		System.out.println("This is a larger positive number..");
	}
}
}
