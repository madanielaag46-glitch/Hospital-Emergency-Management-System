
package gui;

import java.awt.*;
import java.awt.event.*;

public class AWTWindow extends Frame {

    private Label messageLabel;
    private Button closeButton;

    public AWTWindow() {

        setTitle("Hospital AWT Window");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);

        messageLabel = new Label(
            "Hospital Emergency System - AWT Demonstration"
        );

        closeButton = new Button("CLOSE WINDOW");

        add(messageLabel);
        add(closeButton);

        // AWT ActionListener
        closeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                messageLabel.setText(
                    "AWT Window Closed."
                );

                dispose();
            }
        });

        // Window listener
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }
}
