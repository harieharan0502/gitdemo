package trianglechecker;

public class TriangleTypeChecker {

	public static void main(String[] args) {
		int sideA=55;
		int sideB=55;
		int sideC=56;
		 if ((sideA+sideB<=sideC)||(sideA+sideC<=sideB)||(sideB+sideC<=sideA)) {
			 System.out.println("This is not an triangle !");
		 }else if((sideA==sideB) &&(sideC==sideA)){
			 System.out.println("This is an equilateral triangle");
		 }else if((sideA==sideB)||(sideB==sideC)){
			 System.out.println("This is an isoleces triangle");
		 }else {
			 System.out.println("This is a scalene");
		 }
	}
}
