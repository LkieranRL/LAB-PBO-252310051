package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class Latihan08_ActionListener extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTextField txtLoginEmail;
    private JPasswordField txtLoginPassword;

    private JTextField txtFullname;
    private JTextField txtEmail;
    private JTextField txtPhone;

    private JRadioButton rbFemale;
    private JRadioButton rbMale;
    private ButtonGroup genderGroup;

    private JComboBox<String> cbCitizenship;

    private JTextField txtNPM;
    private JTextField txtNama;

    private JRadioButton rbA;
    private JRadioButton rbB;
    private JRadioButton rbC;
    private JRadioButton rbD;
    private JRadioButton rbE;
    private JRadioButton rbF;

    private ButtonGroup nilaiGroup;

    private JButton btnSave;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable table;
    private DefaultTableModel tableModel;

    private final String emailValid = "emailkamu@ibik.ac.id";
    private final String passwordValid = "NPM_KAMU";
    private final String namaValid = "Nama Kamu";

    public Latihan08_ActionListener() {

        setTitle("Portal Aplikasi PBO");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRegisterPanel(), "REGISTER");
        mainPanel.add(createGradePanel(), "GRADE");

        add(mainPanel);

        cardLayout.show(mainPanel, "LOGIN");

    }

    private JPanel createLoginPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 247, 250));

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setPreferredSize(new Dimension(380, 300));

        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("LOGIN");

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        formPanel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;

        formPanel.add(new JLabel("Email"), gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        txtLoginEmail = new JTextField();
        txtLoginEmail.setPreferredSize(new Dimension(200, 38));

        formPanel.add(txtLoginEmail, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 1;

        formPanel.add(new JLabel("Password"), gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        txtLoginPassword = new JPasswordField();
        txtLoginPassword.setPreferredSize(new Dimension(200, 38));

        formPanel.add(txtLoginPassword, gbc);

        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 2, 10, 0)
        );

        buttonPanel.add(btnRegister);
        buttonPanel.add(btnLogin);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel);

        btnRegister.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                clearRegisterForm();

                setSize(450, 350);
                setLocationRelativeTo(null);

                cardLayout.show(mainPanel, "REGISTER");

            }

        });

        btnLogin.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String email = txtLoginEmail.getText().trim();

                String password = new String(
                    txtLoginPassword.getPassword()
                );

                if (email.isEmpty() || password.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        Latihan08_ActionListener.this,
                        "Silahkan mengisi data dengan benar",
                        "Peringatan",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else if (!email.equals(emailValid) ||
                           !password.equals(passwordValid)) {

                    JOptionPane.showMessageDialog(
                        Latihan08_ActionListener.this,
                        "Data yang anda masukan salah",
                        "Login Gagal",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        Latihan08_ActionListener.this,
                        "Data ditemukan\nSelamat datang " + namaValid,
                        "Berhasil",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    setSize(1000, 600);
                    setLocationRelativeTo(null);

                    cardLayout.show(mainPanel, "GRADE");

                }

            }

        });

        return panel;

    }

    private JPanel createRegisterPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 10, 25)
        );

        JPanel formPanel = new JPanel(
            new GridLayout(5, 2, 10, 15)
        );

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

        JPanel genderPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 5, 0)
        );

        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male");

        genderGroup = new ButtonGroup();

        genderGroup.add(rbFemale);
        genderGroup.add(rbMale);

        genderPanel.add(rbFemale);
        genderPanel.add(rbMale);

        formPanel.add(genderPanel);

        formPanel.add(new JLabel("Citizenship"));

        cbCitizenship = new JComboBox<>(
            new String[]{
                "-- Select Citizenship --",
                "Indonesia"
            }
        );

        formPanel.add(cbCitizenship);

        JButton btnSubmit = new JButton("Submit");

        JPanel buttonPanel = new JPanel(new BorderLayout());

        buttonPanel.add(btnSubmit, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "copyright IBIK @ 2022",
            SwingConstants.CENTER
        );

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        btnSubmit.addActionListener(new ActionListener() {

            @Override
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
                        Latihan08_ActionListener.this,
                        "Data tidak boleh kosong. Silakan periksa kembali isian anda.",
                        "Peringatan",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    String data =
                        "Data anda adalah:\n" +
                        "Fullname: " + fullname +
                        "\nEmail: " + email +
                        "\nPhone: " + phone +
                        "\nGender: " + gender +
                        "\nCitizenship: " + citizenship;

                    JOptionPane.showMessageDialog(
                        Latihan08_ActionListener.this,
                        data,
                        "Berhasil Ditambahkan",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    clearRegisterForm();

                    setSize(1000, 600);
                    setLocationRelativeTo(null);

                    cardLayout.show(mainPanel, "LOGIN");

                }

            }

        });

        return panel;

    }

    private JPanel createGradePanel() {

        JPanel main = new JPanel(new BorderLayout(10, 15));

        main.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JMenuBar menuBar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenu menuEdit = new JMenu("Edit");
        JMenu menuHelp = new JMenu("Help");

        JMenuItem menuNew = new JMenuItem("New");
        JMenuItem menuSave = new JMenuItem("Save");
        JMenuItem menuExit = new JMenuItem("Exit");

        JMenuItem menuClear = new JMenuItem("Clear");
        JMenuItem menuAbout = new JMenuItem("About");

        menuFile.add(menuNew);
        menuFile.add(menuSave);
        menuFile.addSeparator();
        menuFile.add(menuExit);

        menuEdit.add(menuClear);
        menuHelp.add(menuAbout);

        menuBar.add(menuFile);
        menuBar.add(menuEdit);
        menuBar.add(menuHelp);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(menuBar, BorderLayout.NORTH);

        JLabel title = new JLabel(
            "FORM PENILAIAN MATAKULIAH PBO",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 23));

        title.setBorder(
            BorderFactory.createEmptyBorder(15, 0, 10, 0)
        );

        topPanel.add(title, BorderLayout.CENTER);

        main.add(topPanel, BorderLayout.NORTH);

        JPanel content = new JPanel(
            new GridLayout(1, 2, 15, 0)
        );

        JPanel inputPanel = new JPanel(
            new BorderLayout(10, 15)
        );

        inputPanel.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Data Mahasiswa"
            )
        );

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        gbc.gridy = 0;

        formPanel.add(new JLabel("NPM"), gbc);

        txtNPM = new JTextField();
        txtNPM.setPreferredSize(new Dimension(100, 40));

        gbc.gridy = 1;

        formPanel.add(txtNPM, gbc);

        gbc.gridy = 2;

        formPanel.add(new JLabel("Nama"), gbc);

        txtNama = new JTextField();
        txtNama.setPreferredSize(new Dimension(100, 40));

        gbc.gridy = 3;

        formPanel.add(txtNama, gbc);

        gbc.gridy = 4;

        formPanel.add(new JLabel("Nilai"), gbc);

        JPanel radioPanel = new JPanel(
            new GridLayout(1, 6, 5, 0)
        );

        rbA = new JRadioButton("A");
        rbB = new JRadioButton("B");
        rbC = new JRadioButton("C");
        rbD = new JRadioButton("D");
        rbE = new JRadioButton("E");
        rbF = new JRadioButton("F");

        nilaiGroup = new ButtonGroup();

        JRadioButton[] radios = {
            rbA, rbB, rbC, rbD, rbE, rbF
        };

        for (JRadioButton radio : radios) {

            nilaiGroup.add(radio);
            radioPanel.add(radio);

        }

        gbc.gridy = 5;

        formPanel.add(radioPanel, gbc);

        inputPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 3, 8, 0)
        );

        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnSave);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 15, 10)
        );

        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {
            "NPM",
            "Nama",
            "Nilai"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        table = new JTable(tableModel);

        table.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout());

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        content.add(inputPanel);
        content.add(tablePanel);

        main.add(content, BorderLayout.CENTER);

        btnSave.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                saveData();
            }

        });

        btnDelete.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                deleteData();
            }

        });

        btnClear.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                clearGradeForm();
            }

        });

        menuNew.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                clearGradeForm();
            }

        });

        menuSave.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                saveData();
            }

        });

        menuClear.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                clearGradeForm();
            }

        });

        menuExit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }

        });

        menuAbout.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(
                    Latihan08_ActionListener.this,
                    "Form Penilaian Mata Kuliah PBO",
                    "About",
                    JOptionPane.INFORMATION_MESSAGE
                );

            }

        });

        return main;

    }

    private void saveData() {

        String npm = txtNPM.getText().trim();
        String nama = txtNama.getText().trim();

        String nilai = "";

        if (rbA.isSelected()) {
            nilai = "A";
        } else if (rbB.isSelected()) {
            nilai = "B";
        } else if (rbC.isSelected()) {
            nilai = "C";
        } else if (rbD.isSelected()) {
            nilai = "D";
        } else if (rbE.isSelected()) {
            nilai = "E";
        } else if (rbF.isSelected()) {
            nilai = "F";
        }

        if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Silakan lengkapi semua data mahasiswa!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        tableModel.addRow(new Object[]{
            npm,
            nama,
            nilai
        });

        JOptionPane.showMessageDialog(
            this,
            "Data mahasiswa berhasil disimpan!"
        );

        clearGradeForm();

    }

    private void deleteData() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Silakan pilih data yang ingin dihapus!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;

        }

        tableModel.removeRow(selectedRow);

        JOptionPane.showMessageDialog(
            this,
            "Data mahasiswa berhasil dihapus!"
        );

        clearGradeForm();

    }

    private void clearGradeForm() {

        txtNPM.setText("");
        txtNama.setText("");

        nilaiGroup.clearSelection();

        table.clearSelection();

        txtNPM.requestFocus();

    }

    private void clearRegisterForm() {

        txtFullname.setText("");
        txtEmail.setText("");
        txtPhone.setText("");

        genderGroup.clearSelection();

        cbCitizenship.setSelectedIndex(0);

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Latihan08_ActionListener().setVisible(true);
        });

    }

}