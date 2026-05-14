package interfaceprogram;

class Card extends Payment {

    Card(double amount) {
        super(amount);
    }

    void paymentInfo(double amount) {
        System.out.println("Card payment amount: " + amount);
    }

    public void refund() {
        System.out.println("Card refund initiated");
    }

}