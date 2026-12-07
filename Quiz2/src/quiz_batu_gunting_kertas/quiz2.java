package quiz_batu_gunting_kertas;

import java.awt.EventQueue;
import java.awt.Font;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

public class quiz2 extends JFrame {

    JLabel lblNama, lblPemain, lblKomputer, lblHasil, lblSkor;
    JButton btnGunting, btnKertas, btnBatu;

    String namaPemain;

    int pointUser = 0;
    int pointKomp = 0;

    String[] pilihan = {"Gunting", "Batu", "Kertas"};

    Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            quiz2 frame = new quiz2();
            frame.setVisible(true);
        });
    }

    public quiz2() {

        setTitle("Game Gunting Batu Kertas");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        namaPemain = JOptionPane.showInputDialog(
            this,
            "Masukkan Nama Kamu :",
            "Selamat Datang",
            JOptionPane.QUESTION_MESSAGE
        );

        if (namaPemain == null || namaPemain.trim().isEmpty()) {
            namaPemain = "Pemain";
        }

        JLabel lblJudul = new JLabel("GUNTING BATU KERTAS");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setBounds(50, 20, 350, 30);
        add(lblJudul);

        lblNama = new JLabel("Halo, " + namaPemain + " Semoga beruntung ^^");
        lblNama.setHorizontalAlignment(SwingConstants.CENTER);
        lblNama.setBounds(50, 60, 350, 25);
        add(lblNama);

        lblPemain = new JLabel("Pilihan Kamu : -");
        lblPemain.setBounds(100, 105, 250, 25);
        add(lblPemain);

        lblKomputer = new JLabel("Pilihan Komputer : -");
        lblKomputer.setBounds(100, 135, 250, 25);
        add(lblKomputer);

        lblHasil = new JLabel("Silakan pilih!");
        lblHasil.setFont(new Font("Arial", Font.BOLD, 18));
        lblHasil.setHorizontalAlignment(SwingConstants.CENTER);
        lblHasil.setBounds(50, 175, 350, 30);
        add(lblHasil);

        lblSkor = new JLabel("Point sementara : Kamu 0 - 0 Komputer");
        lblSkor.setHorizontalAlignment(SwingConstants.CENTER);
        lblSkor.setBounds(50, 220, 350, 25);
        add(lblSkor);

        btnGunting = new JButton("Gunting");
        btnGunting.setBounds(35, 280, 110, 40);
        add(btnGunting);

        btnKertas = new JButton("Kertas");
        btnKertas.setBounds(165, 280, 110, 40);
        add(btnKertas);

        btnBatu = new JButton("Batu");
        btnBatu.setBounds(295, 280, 110, 40);
        add(btnBatu);

        btnGunting.addActionListener(e -> mainkan("Gunting"));
        btnKertas.addActionListener(e -> mainkan("Kertas"));
        btnBatu.addActionListener(e -> mainkan("Batu"));
    }

    public void mainkan(String pemain) {

        String komputer = pilihan[random.nextInt(pilihan.length)];

        lblPemain.setText("Pilihan Kamu : " + pemain);
        lblKomputer.setText("Pilihan Komputer : " + komputer);

        String hasil;

        if (pemain.equals(komputer)) {

            hasil = "Pilihannya sama, coba lagi yuk";

        } else if (
            (pemain.equals("Gunting") && komputer.equals("Kertas")) ||
            (pemain.equals("Kertas") && komputer.equals("Batu")) ||
            (pemain.equals("Batu") && komputer.equals("Gunting"))
        ) {

            hasil = "Yuhu kamu menang!!";
            pointUser++;

        } else {

            hasil = "Yah kamu kalah :((";
            pointKomp++;
        }

        lblHasil.setText(hasil);

        lblSkor.setText("Point sementara : Kamu " +
                pointUser + " - " + pointKomp + " Komputer");

        JOptionPane.showMessageDialog(
            this,
            "Pilihan Kamu     : " + pemain +
            "\nPilihan Komputer : " + komputer +
            "\n\n" + hasil,
            "Hasil Permainan",
            JOptionPane.INFORMATION_MESSAGE
        );

        if (pointUser == 3 || pointKomp == 3) {

            String hasilAkhir;

            if (pointKomp == 3) {
                hasilAkhir = "Komputer menang, kamu kalah hahahaha";
            } else {
                hasilAkhir = "Selamat, kamu memenangkan game ini!!!!";
            }

            JOptionPane.showMessageDialog(
                this,
                "Hasil akhir = Kamu " + pointUser +
                " - " + pointKomp + " Komputer\n\n" +
                hasilAkhir,
                "Game Selesai",
                JOptionPane.INFORMATION_MESSAGE
            );

            btnGunting.setEnabled(false);
            btnKertas.setEnabled(false);
            btnBatu.setEnabled(false);

            lblHasil.setText("Permainan selesai!");

        } else {

            lblPemain.setText("Pilihan Kamu : -");
            lblKomputer.setText("Pilihan Komputer : -");
            lblHasil.setText("Silakan pilih!");
        }
    }
}
