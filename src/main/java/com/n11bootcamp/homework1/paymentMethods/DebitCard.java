package com.n11bootcamp.homework1.paymentMethods;

public class DebitCard extends PaymentMethod {

    public DebitCard() {
        super("Kredi Kartı" , 0);
    }

    @Override
    public String pay(double amount) {
        return (amount + " TL ödeme KREDİ KARTI ile alınıştır." );
    }
}
