package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class Latihan04 extends JFrame {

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

    public Latihan04() {

        setTitle("Latihan 05");
        setSize(1050, 600);
        setMinimumSize(new Dimension(850, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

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

        setJMenuBar(menuBar);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel lblTitle = new JLabel(
            "FORM PENILAIAN MATAKULIAH PBO",
            SwingConstants.CENTER
        );

        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setPreferredSize(new Dimension(0, 55));

        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel inputPanel = new JPanel(new BorderLayout(10, 20));

        inputPanel.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Data Mahasiswa",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 15)
            )
        );

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblNPM = new JLabel("NPM");
        lblNPM.setFont(new Font("Arial", Font.BOLD, 15));

        gbc.gridy = 0;
        formPanel.add(lblNPM, gbc);

        txtNPM = new JTextField();
        txtNPM.setFont(new Font("Arial", Font.PLAIN, 16));
        txtNPM.setPreferredSize(new Dimension(100, 42));

        gbc.gridy = 1;
        formPanel.add(txtNPM, gbc);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setFont(new Font("Arial", Font.BOLD, 15));

        gbc.gridy = 2;
        formPanel.add(lblNama, gbc);

        txtNama = new JTextField();
        txtNama.setFont(new Font("Arial", Font.PLAIN, 16));
        txtNama.setPreferredSize(new Dimension(100, 42));

        gbc.gridy = 3;
        formPanel.add(txtNama, gbc);

        JLabel lblNilai = new JLabel("Nilai");
        lblNilai.setFont(new Font("Arial", Font.BOLD, 15));

        gbc.gridy = 4;
        formPanel.add(lblNilai, gbc);

        JPanel radioPanel = new JPanel(
            new GridLayout(1, 6, 8, 0)
        );

        rbA = new JRadioButton("A");
        rbB = new JRadioButton("B");
        rbC = new JRadioButton("C");
        rbD = new JRadioButton("D");
        rbE = new JRadioButton("E");
        rbF = new JRadioButton("F");

        nilaiGroup = new ButtonGroup();

        nilaiGroup.add(rbA);
        nilaiGroup.add(rbB);
        nilaiGroup.add(rbC);
        nilaiGroup.add(rbD);
        nilaiGroup.add(rbE);
        nilaiGroup.add(rbF);

        JRadioButton[] radioButtons = {
            rbA, rbB, rbC, rbD, rbE, rbF
        };

        for (JRadioButton radio : radioButtons) {
            radio.setFont(new Font("Arial", Font.PLAIN, 16));
            radioPanel.add(radio);
        }

        gbc.gridy = 5;
        formPanel.add(radioPanel, gbc);

        inputPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 3, 10, 0)
        );

        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 15, 15)
        );

        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        JButton[] buttons = {
            btnSave, btnDelete, btnClear
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setPreferredSize(new Dimension(100, 48));
            button.setFocusPainted(false);
        }

        buttonPanel.add(btnSave);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {
            "NPM",
            "Nama",
            "Nilai"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        table = new JTable(tableModel);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(inputPanel);
        contentPanel.add(tablePanel);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        btnSave.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                saveData();
            }

        });

        btnDelete.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                deleteData();
            }

        });

        btnClear.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                clearForm();
            }

        });

        menuNew.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                clearForm();
            }

        });

        menuSave.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                saveData();
            }

        });

        menuExit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                dispose();
            }

        });

        menuClear.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                clearForm();
            }

        });

        menuAbout.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    Latihan04.this,
                    "Form Penilaian Mata Kuliah PBO\nLatihan 05",
                    "About",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        });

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

        clearForm();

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

        clearForm();

    }

    private void clearForm() {

        txtNPM.setText("");
        txtNama.setText("");
        nilaiGroup.clearSelection();
        table.clearSelection();

        txtNPM.requestFocus();

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Latihan04().setVisible(true);
        });

    }

}