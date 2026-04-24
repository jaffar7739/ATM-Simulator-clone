package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ChangePIN extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JPasswordField pf1, pf2, pf3;
    JButton b1, b2;
    String pin;

    ChangePIN(String pin) {
        this.pin = pin;

        setTitle("Change PIN");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        l1 = new JLabel("CHANGE YOUR PIN");
        l1.setFont(new Font("Arial", Font.BOLD, 28));
        l1.setBounds(200, 40, 400, 40);
        add(l1);

        l2 = new JLabel("Current PIN:");
        l2.setFont(new Font("Arial", Font.BOLD, 18));
        l2.setBounds(100, 130, 200, 30);
        add(l2);

        pf1 = new JPasswordField();
        pf1.setBounds(300, 130, 200, 30);
        pf1.setFont(new Font("Arial", Font.BOLD, 14));
        add(pf1);

        l3 = new JLabel("New PIN:");
        l3.setFont(new Font("Arial", Font.BOLD, 18));
        l3.setBounds(100, 200, 200, 30);
        add(l3);

        pf2 = new JPasswordField();
        pf2.setBounds(300, 200, 200, 30);
        pf2.setFont(new Font("Arial", Font.BOLD, 14));
        add(pf2);

        l4 = new JLabel("Confirm New PIN:");
        l4.setFont(new Font("Arial", Font.BOLD, 18));
        l4.setBounds(100, 270, 200, 30);
        add(l4);

        pf3 = new JPasswordField();
        pf3.setBounds(300, 270, 200, 30);
        pf3.setFont(new Font("Arial", Font.BOLD, 14));
        add(pf3);

        b1 = new JButton("CHANGE PIN");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Arial", Font.BOLD, 14));
        b1.setBounds(150, 360, 150, 35);
        add(b1);

        b2 = new JButton("BACK");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Arial", Font.BOLD, 14));
        b2.setBounds(320, 360, 150, 35);
        add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        setSize(650, 480);
        setLocation(550, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            if (ae.getSource() == b1) {
                String currentPIN = new String(pf1.getPassword());
                String newPIN = new String(pf2.getPassword());
                String confirmPIN = new String(pf3.getPassword());

                // Check current PIN is correct
                if (!currentPIN.equals(pin)) {
                    JOptionPane.showMessageDialog(null,
                            "Current PIN is incorrect!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check new PIN fields match
                if (!newPIN.equals(confirmPIN)) {
                    JOptionPane.showMessageDialog(null,
                            "New PIN and Confirm PIN do not match!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check new PIN is not empty and is 4 digits
                if (newPIN.length() != 4) {
                    JOptionPane.showMessageDialog(null,
                            "PIN must be exactly 4 digits!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Update PIN in database
                Conn c1 = new Conn();
                String q = "update login set pin = '" + newPIN + "' where pin = '" + pin + "'";
                c1.s.executeUpdate(q);

                JOptionPane.showMessageDialog(null,
                        "PIN Changed Successfully!\nPlease login again with your new PIN.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);

                // Go back to login
                setVisible(false);
                new Login().setVisible(true);

            } else if (ae.getSource() == b2) {
                setVisible(false);
                new Transactions(pin).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}