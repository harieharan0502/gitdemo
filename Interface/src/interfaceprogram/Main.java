package interfaceprogram;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cash c = new Cash(800);
        UPI u = new UPI(5000);
        Card cd = new Card(9000);

        Payment[] p = {c, u, cd};

        System.out.println("Select Payment Method");

        String[] methods = {"Cash", "UPI", "Card"};

        for(int i = 0; i < methods.length; i++) {
            System.out.println((i+1) + ". " + methods[i]);
        }

        int choice = sc.nextInt();

        if(choice >= 1 && choice <= 3) {

            p[choice-1].paymentProcess();
            p[choice-1].paymentInfo(p[choice-1].amount);
            p[choice-1].refund();

        } else {
            System.out.println("Invalid choice");
        }

    }

}
