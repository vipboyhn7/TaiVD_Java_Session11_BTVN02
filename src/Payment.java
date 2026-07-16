abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    abstract void pay();

    public void printAmount() {
        System.out.printf("Số tiền giao dịch: %,.0f VNĐ\n", amount);
    }
}
