package Pembelajaran_4_Array2;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Latihan10 {

    public static void main(String[] args) {

        String field[] = {
            "Nama Lengkap",
            "Alamat",
            "No Telp"
        };

        ArrayList<String> data = new ArrayList<String>();

        for (int i = 0; i < field.length; i++) {

            String nilai = JOptionPane.showInputDialog(
                null,
                "Masukkan " + field[i] + ":",
                field[i],
                JOptionPane.QUESTION_MESSAGE
            );

            data.add(nilai);
        }

        String hasil = "";

        for (int i = 0; i < field.length; i++) {

            hasil += field[i] + " = " + data.get(i) + "\n";

        }

        JOptionPane.showMessageDialog(
            null,
            hasil,
            "Data Pribadi",
            JOptionPane.INFORMATION_MESSAGE
        );

    }
}