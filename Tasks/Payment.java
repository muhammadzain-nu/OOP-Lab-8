package Tasks;

public interface Payment {
    void ProcessPayment();
}
class CreditCard implements Payment{
    @Override
   public void ProcessPayment(){
System.out.println("authorization, clearing, and settlement.(Credit Card)");
    }
}
class PayPal implements Payment{
    @Override
    public void ProcessPayment() {
        System.out.println("Initiation,Authorization, Secure Transmission, Validation & Settlement, and Confirmation(Paypal)");

    }
}
class BankTransfer implements Payment{
    @Override
    public void ProcessPayment() {
        System.out.println("authorization, clearing, and settlement.(Bank)");

    }
}
class mainTesting {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new PayPal();
        Payment p3 = new BankTransfer();

        p1.ProcessPayment();
        p2.ProcessPayment();
        p3.ProcessPayment();
    }
}

