package factory;

public class Razorpay implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Razorpay Payment Started with amount " + amount);
    }
}
