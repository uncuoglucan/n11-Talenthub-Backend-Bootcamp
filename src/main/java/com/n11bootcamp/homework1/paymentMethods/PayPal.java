package com.n11bootcamp.homework1.paymentMethods;

public class PayPal extends PaymentMethod {

    public PayPal() {
        super("PayPal" , 0);
    }

    @Override
    public String pay(double amount) {
        return(amount + " TL ödeme PayPal ile alınıştır." );
    }
}
