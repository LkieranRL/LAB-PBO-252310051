package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Latihan02 extends JFrame {

    private JTextField txtFullname;
    private JTextField txtEmail;
    private JTextField txtPhone;

    private JRadioButton rbFemale;
    private JRadioButton rbMale;

    private JComboBox<String> cbCitizenship;

    private JButton btnSubmit;

    public Latihan02() {

        setTitle("Latihan 02");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));

        formPanel.add(new JLabel("Fullname"));
        txtFullname = new JTextField();
        formPanel.add(txtFullname);

        formPanel.add(new JLabel("Email"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);
        
        formPanel.add(new JLabel("Gender"));

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbFemale);
        genderGroup.add(rbMale);

        genderPanel.add(rbFemale);
        genderPanel.add(rbMale);

        formPanel.add(genderPanel);

        formPanel.add(new JLabel("Citizenship"));

        String[] citizenship = {
            "-- Select Citizenship --",
            "Indonesia"
        };

        cbCitizenship = new JComboBox<>(citizenship);
        formPanel.add(cbCitizenship);

        btnSubmit = new JButton("Submit");

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(btnSubmit, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "copyright IBIK @ 2022",
            SwingConstants.CENTER
        );

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        btnSubmit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String fullname = txtFullname.getText().trim();
                String email = txtEmail.getText().trim();
                String phone = txtPhone.getText().trim();

                String gender = "";

                if (rbFemale.isSelected()) {
                    gender = "Female";
                } else if (rbMale.isSelected()) {
                    gender = "Male";
                }

                String citizenship = "";

                if (cbCitizenship.getSelectedIndex() > 0) {
                    citizenship = cbCitizenship.getSelectedItem().toString();
                }

                if (fullname.isEmpty() ||
                    email.isEmpty() ||
                    phone.isEmpty() ||
                    gender.isEmpty() ||
                    citizenship.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        Latihan02.this,
                        "Data tidak boleh kosong. Silakan periksa kembali isian anda.",
                        "Peringatan",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    String data =
                        "Fullname: " + fullname +
                        "\nEmail: " + email +
                        "\nPhone: " + phone +
                        "\nGender: " + gender +
                        "\nCitizenship: " + citizenship;

                    JOptionPane.showMessageDialog(
                        Latihan02.this,
                        data,
                        "Data Ditemukan",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Latihan02().setVisible(true);
        });

    }
}