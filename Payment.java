package org.example.test2;

public abstract class Payment {
    abstract void pay(int amount);
}
class CreditCardPayment extends Payment{

    @Override
    void pay(int amount) {
        System.out.println("Paid with Credit Card with "+amount);
    }
}
class UPIPayment extends Payment{
    @Override
    void pay(int amount) {
        System.out.println("Paid with UPI with "+amount);
    }
}
class Main{
    public static void main(String[] args) {
        Payment payment=new CreditCardPayment();
        payment.pay(1000);
        payment=new UPIPayment();
        payment.pay(1000);
    }
}
