package tp3;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class tp3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP3");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 450);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(248, 250, 252));

        ImageIcon icon = new ImageIcon("D:\\UNI\\IHM\\tp3\\embleme.jpg");
        Image scaledImage = icon.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel label = new JLabel();
        label.setText("Ceci est le TP3");
        label.setBounds(95, 85, 260, 260);
        label.setBackground(new Color(226, 232, 240));
        label.setForeground(new Color(30, 41, 59));
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        label.setOpaque(true);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setHorizontalTextPosition(SwingConstants.CENTER);
        label.setVerticalTextPosition(SwingConstants.BOTTOM);
        label.setIcon(scaledIcon);

        Border border = BorderFactory.createLineBorder(new Color(217, 119, 6), 4);
        label.setBorder(border);

        frame.add(label);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
