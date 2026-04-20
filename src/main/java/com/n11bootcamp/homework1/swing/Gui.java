package com.n11bootcamp.homework1.swing;
import com.n11bootcamp.homework1.paymentMethods.PaymentMethod;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Gui {

    public static void swingGui(ArrayList<PaymentMethod> options) {
        JFrame frame = new JFrame("Yeni Ödeme Yöntemi Entegrasyonu");

        JLabel dropdownLabel = new JLabel("Ödeme Yöntemi:");
        dropdownLabel.setBounds(50, 100, 120, 30);

        JComboBox<PaymentMethod> dropdown = new JComboBox<>(options.toArray(new PaymentMethod[0]));
        dropdown.setBounds(180, 100, 150, 30);

        JLabel amountLabel = new JLabel("Tutar:");
        amountLabel.setBounds(50, 150, 120, 30);

        JTextField amountField = new JTextField();
        amountField.setBounds(180, 150, 150, 30);

        JButton button = new JButton("Ödeme Yap");
        button.setBounds(180, 190, 150, 40);

        JLabel resultTitle = new JLabel("Sonuç:");
        resultTitle.setBounds(50, 260, 120, 30);

        JTextArea resultValue = new JTextArea();
        resultValue.setBounds(180, 260, 200, 60);
        resultValue.setLineWrap(true);
        resultValue.setWrapStyleWord(true);
        resultValue.setEditable(false);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    PaymentMethod selected =
                            (PaymentMethod) dropdown.getSelectedItem();

                    double amount = Double.parseDouble(amountField.getText());

                    resultValue.setText(selected.pay(amount));

                } catch (Exception ex) {
                    resultValue.setText("Lütfen geçerli bir tutar girin.");
                }
            }
        });

        frame.add(dropdownLabel);
        frame.add(dropdown);
        frame.add(amountLabel);
        frame.add(amountField);
        frame.add(button);
        frame.add(resultTitle);
        frame.add(resultValue);

        frame.setSize(450, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
