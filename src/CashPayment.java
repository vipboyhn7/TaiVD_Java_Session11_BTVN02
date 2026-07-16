public class CashPayment extends Payment {

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Trạng thái: Đã thanh toán bằng Tiền mặt (COD) khi nhận hàng.");
    }
}
