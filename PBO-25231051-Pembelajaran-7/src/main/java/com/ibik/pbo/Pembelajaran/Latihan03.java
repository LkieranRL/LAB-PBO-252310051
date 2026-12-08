package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Latihan03 extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox cbRemember;
    private JButton btnLogin;

    private final String emailValid = "252310051@Student.ibik.ac.id";
    private final String passwordValid = "252310051";
    private final String namaValid = "Lourentius Keiran R.L.";

    public Latihan03() {

        setTitle("Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel lblEmail = new JLabel("Email");
        txtEmail = new JTextField();

        JLabel lblPassword = new JLabel("Password");
        txtPassword = new JPasswordField();

        cbRemember = new JCheckBox("Remember Password");

        btnLogin = new JButton("Login");

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(cbRemember);
        panel.add(new JLabel(""));

        panel.add(new JLabel(""));
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String email = txtEmail.getText().trim();
                String password = new String(txtPassword.getPassword());

                if (email.isEmpty() || password.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        Latihan03.this,
                        "Silahkan mengisi data dengan benar",
                        "Peringatan",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else if (!email.equals(emailValid) ||
                           !password.equals(passwordValid)) {

                    JOptionPane.showMessageDialog(
                        Latihan03.this,
                        "Data yang anda masukan salah",
                        "Login Gagal",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        Latihan03.this,
                        "Selamat Datang " + namaValid,
                        "Login Berhasil",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                }

            }

        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Latihan03().setVisible(true);
        });

    }
}