
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        // Set the appearance of the application
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println("Default appearance will be used.");
        }

        // Launch the hospital application
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                "Hospital Emergency Triage and Patient Processing System"
            );

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 650);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            // Header panel
            JPanel headerPanel = new JPanel();
            headerPanel.setBackground(new Color(25, 55, 90));
            headerPanel.setPreferredSize(new Dimension(1000, 100));
            headerPanel.setLayout(new GridLayout(2, 1));

            JLabel title = new JLabel(
                "HOSPITAL EMERGENCY TRIAGE SYSTEM",
                SwingConstants.CENTER
            );

            title.setForeground(Color.WHITE);
            title.setFont(new Font("Arial", Font.BOLD, 24));

            JLabel subtitle = new JLabel(
                "Patient Registration and Emergency Processing",
                SwingConstants.CENTER
            );

            subtitle.setForeground(Color.WHITE);
            subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

            headerPanel.add(title);
            headerPanel.add(subtitle);

            // Welcome panel
            JPanel welcomePanel = new JPanel();
            welcomePanel.setLayout(new GridLayout(4, 1, 10, 10));
            welcomePanel.setBorder(
                BorderFactory.createEmptyBorder(100, 150, 100, 150)
            );

            JLabel welcome = new JLabel(
                "Welcome to the Hospital Emergency Department",
                SwingConstants.CENTER
            );

            welcome.setFont(new Font("Arial", Font.BOLD, 20));

            JLabel description = new JLabel(
                "Manage patient registration, triage, rooms, and diagnostics.",
                SwingConstants.CENTER
            );

            description.setFont(new Font("Arial", Font.PLAIN, 14));

            JButton startButton = new JButton("START SYSTEM");
            startButton.setFont(new Font("Arial", Font.BOLD, 16));
            startButton.setBackground(new Color(25, 120, 90));
            startButton.setForeground(Color.WHITE);
            startButton.setFocusPainted(false);

            JLabel footer = new JLabel(
                "Developed by Team 01 | Java OOP Final Project",
                SwingConstants.CENTER
            );

            footer.setFont(new Font("Arial", Font.ITALIC, 12));

            welcomePanel.add(welcome);
            welcomePanel.add(description);
            welcomePanel.add(startButton);
            welcomePanel.add(footer);

            // Button event
            startButton.addActionListener(e -> {
                JOptionPane.showMessageDialog(
                    frame,
                    "Hospital Emergency System is starting!",
                    "System Started",
                    JOptionPane.INFORMATION_MESSAGE
                );
            });

            // Add components to frame
            frame.add(headerPanel, BorderLayout.NORTH);
            frame.add(welcomePanel, BorderLayout.CENTER);

            // Display application
            frame.setVisible(true);
        });
    }
}
