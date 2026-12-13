
package gui;

import javax.swing.*;
import java.awt.*;

public class HospitalGUI extends JFrame {

    private JLabel titleLabel;
    private JButton patientButton;
    private JButton roomButton;
    private JButton reportButton;
    private JButton awtButton;

    public HospitalGUI() {

        setTitle("Hospital Emergency Triage System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 55, 90));
        headerPanel.setPreferredSize(new Dimension(1000, 100));
        headerPanel.setLayout(new GridLayout(2, 1));

        titleLabel = new JLabel(
            "HOSPITAL EMERGENCY TRIAGE SYSTEM",
            SwingConstants.CENTER
        );

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Hospital Patient Management Dashboard",
            SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);

        headerPanel.add(titleLabel);
        headerPanel.add(subtitle);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(2, 2, 20, 20));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(80, 120, 80, 120)
        );

        patientButton = new JButton("PATIENT MANAGEMENT");
        roomButton = new JButton("ROOM MANAGEMENT");
        reportButton = new JButton("GENERATE REPORT");
        awtButton = new JButton("OPEN AWT WINDOW");

        JButton[] buttons = {
            patientButton, roomButton,
            reportButton, awtButton
        };

        for (JButton button : buttons) {

            button.setFont(
                new Font("Arial", Font.BOLD, 15)
            );

            button.setBackground(new Color(25, 120, 90));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);

            mainPanel.add(button);
        }

        // Button events
        patientButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Patient Management selected."
            )
        );

        roomButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Room Management selected."
            )
        );

        reportButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Report section selected."
            )
        );

        awtButton.addActionListener(e -> {
            AWTWindow awtWindow = new AWTWindow();
            awtWindow.setVisible(true);
        });

        // Footer
        JLabel footer = new JLabel(
            "TEAM 01 | HOSPITAL EMERGENCY DEPARTMENT",
            SwingConstants.CENTER
        );

        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // Add panels
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }
}
