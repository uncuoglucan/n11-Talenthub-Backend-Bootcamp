package com.n11bootcamp.homework1;

import com.n11bootcamp.homework1.paymentMethods.PaymentMethod;
import com.n11bootcamp.homework1.swing.Gui;
import com.n11bootcamp.homework1.util.SQLiteUtil;
import org.reflections.Reflections;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Set;

@SpringBootApplication
public class HomeworkApplication {

	public static void main(String[] args) {

        SQLiteUtil.init();
        Reflections reflections = new Reflections("com.n11bootcamp.homework1.paymentMethods");

        Set<Class<? extends PaymentMethod>> classes =
                reflections.getSubTypesOf(PaymentMethod.class);

        ArrayList<PaymentMethod> options = new ArrayList<>();

        try {
            for (Class<? extends PaymentMethod> cls : classes) {
                options.add(cls.getDeclaredConstructor().newInstance());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Gui.swingGui(options);
    }
}


