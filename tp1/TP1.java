package tp1;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class tp1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP1");
        frame.setTitle("TP1");
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(30, 58, 138));

        ImageIcon icon = new ImageIcon("D:\\UNI\\IHM\\tp1\\icone.jpg");
        frame.setIconImage(icon.getImage());

        JLabel label = new JLabel("Bonjour !", SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        frame.add(label);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
