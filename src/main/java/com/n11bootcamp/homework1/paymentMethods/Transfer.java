package com.n11bootcamp.homework1.paymentMethods;

public class Transfer extends PaymentMethod{

    public Transfer() {
        super("Havale" , 0);
    }

    @Override
    public String pay(double amount) {
        return(amount + " TL ödeme HAVALE ile alınıştır." );
    }
}
