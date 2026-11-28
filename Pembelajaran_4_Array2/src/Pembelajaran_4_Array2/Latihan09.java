package Pembelajaran_4_Array2;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Latihan09 {

    public static void main(String[] args) {

        int jumlah;

        jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah array:")
        );

        ArrayList<Integer> x = new ArrayList<Integer>();

        for (int i = 0; i < jumlah; i++) {

            int nilai = Integer.parseInt(
                JOptionPane.showInputDialog(
                    null,
                    "Masukkan angka:",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
                )
            );

            x.add(nilai);
        }

        // Mencari nilai terbesar dan terkecil
        int terbesar = x.get(0);
        int terkecil = x.get(0);

        for (int i = 0; i < x.size(); i++) {

            if (x.get(i) > terbesar) {
                terbesar = x.get(i);
            }

            if (x.get(i) < terkecil) {
                terkecil = x.get(i);
            }
        }

        String hasil = "";

        for (int i = 0; i < x.size(); i++) {
            hasil += "x[" + i + "]=" + x.get(i) + "\n";
        }

        hasil += "\nNilai terbesar = " + terbesar;
        hasil += "\nNilai terkecil = " + terkecil;

        JOptionPane.showMessageDialog(
            null,
            hasil,
            "Output array",
            JOptionPane.INFORMATION_MESSAGE
        );

    }
}
