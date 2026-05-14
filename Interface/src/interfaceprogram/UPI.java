package interfaceprogram;
class UPI extends Payment {

    UPI(double amount) {
        super(amount);
    }

    void paymentInfo(double amount) {
        System.out.println("UPI payment amount: " + amount);
    }

    public void refund() {
        System.out.println("UPI refund initiated");
    }

}