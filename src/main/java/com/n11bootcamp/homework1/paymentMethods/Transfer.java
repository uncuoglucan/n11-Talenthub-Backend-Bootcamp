package com.n11bootcamp.homework1.paymentMethods;

import static com.n11bootcamp.homework1.util.SQLiteUtil.saveToDb;

public class Transfer extends PaymentMethod{

    public Transfer() {
        super("Havale" , 0);
    }

    @Override
    public String pay(double amount) {

        saveToDb("Havale", amount);
        return(amount + " TL ödeme HAVALE ile alınıştır." );
    }
}
