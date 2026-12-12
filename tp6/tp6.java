package tp6;

import java.awt.*;
import javax.swing.*;

public class tp6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP6");
        frame.setTitle("TP6");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);

        JLabel firstName = new JLabel("First Name:");
        firstName.setBounds(25, 25, 100, 50);
        JTextField tx1 = new JTextField();
        tx1.setBounds(150, 25, 225, 50);

        JLabel lastName = new JLabel("Last Name:");
        lastName.setBounds(25, 100, 100, 50);
        JTextField tx2 = new JTextField();
        tx2.setBounds(150, 100, 225, 50);

        JLabel birthday = new JLabel("Birthday:");
        birthday.setBounds(25, 175, 100, 50);
        JTextField tx3 = new JTextField();
        tx3.setBounds(150, 175, 225, 50);

        JLabel phoneNum = new JLabel("Phone Number:");
        phoneNum.setBounds(25, 250, 100, 50);
        JTextField tx4 = new JTextField();
        tx4.setBounds(150, 250, 225, 50);

        JLabel address = new JLabel("Address:");
        address.setBounds(25, 325, 100, 50);
        JTextField tx5 = new JTextField();
        tx5.setBounds(150, 325, 225, 50);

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

        frame.setVisible(true);
    }
}
