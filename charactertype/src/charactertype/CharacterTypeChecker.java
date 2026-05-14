package charactertype;

public class CharacterTypeChecker {

	public static void main(String[] args) {
		char lowercase='A';
		char uppercase='a';
		int digit=99;
		char character='@';
		if((lowercase>='a')&&(lowercase<='z')) {
			System.out.println("You have entered a lowecase letter!");
		}else if((uppercase<='A')&&(uppercase<='Z')){
			System.out.println("You have entered a uppercase letter!");
		}else if((digit>=0)&&(digit<=9)) {
			System.out.println("You have entered a numerical single digit value!");
		}else {
			System.out.println("You have entered a special character!");
		}
	}
}
