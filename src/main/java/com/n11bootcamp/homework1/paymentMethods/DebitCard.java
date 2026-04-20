package com.n11bootcamp.homework1.paymentMethods;

import static com.n11bootcamp.homework1.util.SQLiteUtil.saveToDb;

public class DebitCard extends PaymentMethod {

    public DebitCard() {
        super("Kredi Kartı" , 0);
    }

    @Override
    public String pay(double amount) {
        saveToDb("Kredi Kartı", amount);
        return (amount + " TL ödeme KREDİ KARTI ile alınıştır." );
    }
}
