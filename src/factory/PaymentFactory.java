package factory;

public class PaymentFactory {
    public static Payment getPayment(PaymentTypes type){
        switch (type){
            case PaymentTypes.RAZORPAY:
                return new Razorpay();

            default:
                return null;
        }
    }
}
