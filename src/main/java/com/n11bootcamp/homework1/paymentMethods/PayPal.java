package com.n11bootcamp.homework1.paymentMethods;

import com.n11bootcamp.homework1.util.SQLiteUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

import static com.n11bootcamp.homework1.util.SQLiteUtil.saveToDb;

public class PayPal extends PaymentMethod {

    public PayPal() {
        super("PayPal" , 0);
    }

    @Override
    public String pay(double amount) {
        saveToDb("PayPal", amount);
        return(amount + " TL ödeme PayPal ile alınıştır." );
    }
}
