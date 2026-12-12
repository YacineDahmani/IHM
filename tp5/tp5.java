package tp5;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class tp5 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TP5");
        frame.setTitle("TP5");
        frame.setSize(480, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(241, 245, 249));

        JPanel topPanel = new JPanel(null);
        topPanel.setBackground(new Color(30, 41, 59));
        topPanel.setBounds(0, 0, 480, 80);
        JLabel titleLabel = new JLabel("JAVA", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(56, 189, 248));
        titleLabel.setBounds(0, 0, 480, 80);

        JPanel leftPanel = new JPanel(null);
        leftPanel.setBackground(new Color(224, 242, 254));
        leftPanel.setBounds(0, 80, 130, 340);

        JPanel centerPanel = new JPanel(null);
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBounds(130, 80, 200, 340);
        ImageIcon originalIcon = new ImageIcon("tp5/illustration.jpg");
        Image scaledImage = originalIcon.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel("Image", new ImageIcon(scaledImage), SwingConstants.CENTER);
        imageLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        imageLabel.setForeground(new Color(30, 41, 59));
        imageLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        imageLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        imageLabel.setBounds(0, 0, 200, 310);

        JPanel rightPanel = new JPanel(null);
        rightPanel.setBackground(new Color(254, 243, 199));
        rightPanel.setBounds(330, 80, 150, 340);
        JButton button = new JButton("Cliquez ici");
        button.setBounds(20, 240, 110, 34);
        button.setBackground(new Color(37, 99, 235));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (event.getSource() == button) {
                    JFrame newFrame = new JFrame("Clic");
                    newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    newFrame.getContentPane().setBackground(new Color(240, 253, 244));

                    JLabel message = new JLabel("Vous avez cliqué", SwingConstants.CENTER);
                    message.setFont(new Font("SansSerif", Font.BOLD, 24));
                    message.setForeground(new Color(16, 185, 129));

                    newFrame.setSize(380, 300);
                    newFrame.setResizable(false);
                    newFrame.add(message);
                    newFrame.setLocationRelativeTo(null);
                    newFrame.setVisible(true);
                }
            }
        });

        topPanel.add(titleLabel);
        centerPanel.add(imageLabel);
        rightPanel.add(button);

        frame.add(topPanel);
        frame.add(leftPanel);
        frame.add(centerPanel);
        frame.add(rightPanel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
