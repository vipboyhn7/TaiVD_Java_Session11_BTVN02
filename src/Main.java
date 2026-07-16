import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        payments.add(new CashPayment(150000));
        payments.add(new CreditCardPayment(24500000));
        payments.add(new EWalletPayment(830000));

        System.out.println("Hệ thông thanh toán xử lý!!!");
        for (Payment payment : payments) {
            System.out.println("----------------------------");
            payment.printAmount();
            payment.pay();

            if (payment instanceof Refundable refund) {
                refund.refund();
            } else {
                System.out.println("Không hỗ trợ hoàn tiền!");
            }
        }
        System.out.println("-----------------------------------");
    }
}
