package tp6;

import java.awt.*;
import javax.swing.*;

public class tp6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP6");
        frame.setTitle("TP6");
        frame.setSize(480, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(241, 245, 249));

        Font labelFont = new Font("SansSerif", Font.BOLD, 13);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 13);
        Color labelColor = new Color(30, 41, 59);

        JLabel firstName = new JLabel("Prénom :");
        firstName.setBounds(30, 25, 140, 40);
        firstName.setFont(labelFont);
        firstName.setForeground(labelColor);
        JTextField tx1 = new JTextField();
        tx1.setBounds(180, 25, 250, 40);
        tx1.setFont(fieldFont);

        JLabel lastName = new JLabel("Nom :");
        lastName.setBounds(30, 90, 140, 40);
        lastName.setFont(labelFont);
        lastName.setForeground(labelColor);
        JTextField tx2 = new JTextField();
        tx2.setBounds(180, 90, 250, 40);
        tx2.setFont(fieldFont);

        JLabel birthday = new JLabel("Date de naissance :");
        birthday.setBounds(30, 155, 140, 40);
        birthday.setFont(labelFont);
        birthday.setForeground(labelColor);
        JTextField tx3 = new JTextField();
        tx3.setBounds(180, 155, 250, 40);
        tx3.setFont(fieldFont);

        JLabel phoneNum = new JLabel("Téléphone :");
        phoneNum.setBounds(30, 220, 140, 40);
        phoneNum.setFont(labelFont);
        phoneNum.setForeground(labelColor);
        JTextField tx4 = new JTextField();
        tx4.setBounds(180, 220, 250, 40);
        tx4.setFont(fieldFont);

        JLabel address = new JLabel("Adresse :");
        address.setBounds(30, 285, 140, 40);
        address.setFont(labelFont);
        address.setForeground(labelColor);
        JTextField tx5 = new JTextField();
        tx5.setBounds(180, 285, 250, 40);
        tx5.setFont(fieldFont);

        JButton submitBtn = new JButton("Valider");
        submitBtn.setBounds(180, 355, 140, 40);
        submitBtn.setBackground(new Color(37, 99, 235));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(labelFont);
        submitBtn.setFocusPainted(false);

        frame.add(firstName);
        frame.add(tx1);
        frame.add(lastName);
        frame.add(tx2);
        frame.add(birthday);
        frame.add(tx3);
        frame.add(phoneNum);
        frame.add(tx4);
        frame.add(address);
        frame.add(tx5);
        frame.add(submitBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
