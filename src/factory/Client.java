package factory;

public class Client {
    public static void main() {
        Payment payment = PaymentFactory.getPayment(PaymentTypes.RAZORPAY);
        if (payment != null) {
            payment.pay(500);
        }
    }
}
