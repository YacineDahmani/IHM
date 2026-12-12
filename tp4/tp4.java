package tp4;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class tp4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP4");
        frame.setTitle("TP4");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(440, 440);
        frame.setLayout(null);

        frame.getContentPane().setBackground(new Color(241, 245, 249));

        ImageIcon icon = new ImageIcon("D:\\UNI\\IHM\\tp4\\icone.jpg");
        frame.setIconImage(icon.getImage());

        Border border = BorderFactory.createLineBorder(new Color(30, 41, 59), 2);
        Font panelFont = new Font("SansSerif", Font.BOLD, 14);

        JPanel panel1 = new JPanel();
        panel1.setBounds(40, 40, 150, 150);
        panel1.setBackground(new Color(59, 130, 246));
        JLabel label1 = new JLabel("Panneau 1");
        label1.setForeground(Color.WHITE);
        label1.setFont(panelFont);
        panel1.add(label1);
        panel1.setBorder(border);
        frame.add(panel1);

        JPanel panel2 = new JPanel();
        panel2.setBounds(230, 40, 150, 150);
        panel2.setBackground(new Color(16, 185, 129));
        JLabel label2 = new JLabel("Panneau 2");
        label2.setForeground(Color.WHITE);
        label2.setFont(panelFont);
        panel2.add(label2);
        panel2.setBorder(border);
        frame.add(panel2);

        JPanel panel3 = new JPanel();
        panel3.setBounds(40, 210, 150, 150);
        panel3.setBackground(new Color(244, 63, 94));
        JLabel label3 = new JLabel("Panneau 3");
        label3.setForeground(Color.WHITE);
        label3.setFont(panelFont);
        panel3.add(label3);
        panel3.setBorder(border);
        frame.add(panel3);

        JPanel panel4 = new JPanel();
        panel4.setBounds(230, 210, 150, 150);
        panel4.setBackground(new Color(245, 158, 11));
        JLabel label4 = new JLabel("Panneau 4");
        label4.setForeground(new Color(30, 41, 59));
        label4.setFont(panelFont);
        panel4.add(label4);
        panel4.setBorder(border);
        frame.add(panel4);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
