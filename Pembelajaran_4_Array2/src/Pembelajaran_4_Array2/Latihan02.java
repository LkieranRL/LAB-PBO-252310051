package Pembelajaran_4_Array2;

public class Latihan02 {

    public static void main(String[] args) {

        int nilai[] = new int[5];

        for (int i = 0; i < nilai.length; i++) {
            nilai[i] = (i + 1) * 10;
        }

        System.out.println("DAFTAR NILAI ARRAY");

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai index ke-" + i + " = " + nilai[i]);
        }

    }
}