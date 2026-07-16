public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Trạng thái: Đã thanh toán qua Cổng Thẻ Tín Dụng.");
    }

    @Override
    public void refund() {
        System.out.println("Hành động: Đang xử lý hoàn tiền tự động về Thẻ Tín Dụng...");
    }
}
