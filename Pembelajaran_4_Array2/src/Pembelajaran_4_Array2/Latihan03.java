package Pembelajaran_4_Array2;

import javax.swing.JOptionPane;

public class Latihan03 {

    public static void main(String[] args) {

        int jumlah;

        jumlah = Integer.parseInt(
            JOptionPane.showInputDialog("Masukkan jumlah array:")
        );

        int x[] = new int[jumlah];

        for (int i = 0; i < x.length; i++) {

            x[i] = Integer.parseInt(
                JOptionPane.showInputDialog(
                    null,
                    "Masukkan angka:",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
                )
            );

        }

        String hasil = "";

        for (int i = 0; i < x.length; i++) {
            hasil += "x[" + i + "]=" + x[i] + "\n";
        }

        JOptionPane.showMessageDialog(
            null,
            hasil,
            "Output array",
            JOptionPane.INFORMATION_MESSAGE
        );

    }
}