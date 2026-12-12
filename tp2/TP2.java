package tp2;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class tp2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP2");
        frame.setTitle("TP2");
        frame.setSize(460, 380);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        frame.getContentPane().setBackground(new Color(15, 118, 110));

        ImageIcon icon = new ImageIcon("D:\\UNI\\IHM\\tp2\\icone.jpg");
        frame.setIconImage(icon.getImage());

        JLabel label = new JLabel("Ceci est le TP2", SwingConstants.CENTER);
        label.setForeground(new Color(240, 253, 250));
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setBounds(60, 120, 340, 100);
        frame.add(label);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
