package Pembelajaran_4_Array2;

import javax.swing.JOptionPane;

public class Latihan05 {

    public static void main(String[] args) {

        String field[] = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        String data[] = new String[3];

        for (int i = 0; i < field.length; i++) {

            data[i] = JOptionPane.showInputDialog(
                null,
                "Masukkan " + field[i] + ":",
                field[i],
                JOptionPane.QUESTION_MESSAGE
            );

        }

        String hasil = "";

        for (int i = 0; i < field.length; i++) {

            hasil += field[i] + " = " + data[i] + "\n";

        }

        JOptionPane.showMessageDialog(
            null,
            hasil,
            "Data Pribadi",
            JOptionPane.INFORMATION_MESSAGE
        );

    }
}