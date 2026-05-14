package interfaceprogram;

abstract class Payment implements Refund {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void paymentProcess() {
        System.out.println("Processing payment...");
    }

    abstract void paymentInfo(double amount);

}