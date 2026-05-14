package interfaceprogram;

class Cash extends Payment {

    Cash(double amount) {
        super(amount);
    }

    void paymentInfo(double amount) {
        System.out.println("Cash payment amount: " + amount);
    }

    public void refund() {
        System.out.println("Cash refund initiated");
    }

}