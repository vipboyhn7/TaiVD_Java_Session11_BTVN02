public class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Trạng thái: Đã thanh toán qua Ví Điện Tử.");
    }

    @Override
    public void refund() {
        System.out.println("Hành động: Đang xử lý hoàn tiền tự động về Ví Điện Tử...");
    }
}
