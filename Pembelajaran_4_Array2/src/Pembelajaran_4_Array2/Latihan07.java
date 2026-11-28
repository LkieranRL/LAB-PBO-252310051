package Pembelajaran_4_Array2;

import javax.swing.JOptionPane;

public class Latihan07 {

    public static void main(String[] args) {

        int A[][] = new int[2][2];
        int B[][] = new int[2][2];
        int C[][] = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                A[i][j] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        null,
                        "Masukkan angka:",
                        "Matriks A[" + i + "][" + j + "]",
                        JOptionPane.QUESTION_MESSAGE
                    )
                );

            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                B[i][j] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        null,
                        "Masukkan angka:",
                        "Matriks B[" + i + "][" + j + "]",
                        JOptionPane.QUESTION_MESSAGE
                    )
                );

            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                C[i][j] = A[i][j] + B[i][j];

            }
        }

        String hasil = "Matriks C = A + B\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                hasil += C[i][j] + "\t";

            }

            hasil += "\n";
        }

        JOptionPane.showMessageDialog(
            null,
            hasil,
            "Output Matriks C",
            JOptionPane.INFORMATION_MESSAGE
        );

    }
}