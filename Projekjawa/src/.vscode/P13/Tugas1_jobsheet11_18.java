import java.util.Scanner;

public class Tugas1_jobsheet11_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //A
        int[][] survey = new int[10][6];

        System.out.println("Input data survei pelanggan");
        System.out.println("Masukkan nilai 1 sampai 5 untuk setiap pertanyaan:");

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1) + ":");
            for (int j = 0; j < 6; j++) {
                System.out.print("  Pertanyaan " + (j + 1) + " : ");
                survey[i][j] = sc.nextInt();

                while (survey[i][j] < 1 || survey[i][j] > 5) {
                    System.out.print("  Nilai harus 1-5! Ulangi: ");
                    survey[i][j] = sc.nextInt();
                }
            }
            System.out.println();
        }

        //B
        System.out.println("=== Rata tiap responden ===");
        for (int i = 0; i < 10; i++) {
            double total = 0;
            for (int j = 0; j < 6; j++) {
                total += survey[i][j];
            }
            double rata = total / 6.0;
            System.out.printf("Responden %2d : %.2f\n", (i + 1), rata);
        }

        //C
        System.out.println("\n=== Rata tiap pertanyaan ===");
        for (int j = 0; j < 6; j++) {
            double total = 0;
            for (int i = 0; i < 10; i++) {
                total += survey[i][j];
            }
            double rata = total / 10.0;
            System.out.printf("Pertanyaan %d : %.2f\n", (j + 1), rata);
        }

        //D
        System.out.println("\n=== Rata keseluruhan ===");
        double totalAll = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                totalAll += survey[i][j];
            }
        }
        double rataAll = totalAll / 60.0;
        System.out.printf("Rata-rata keseluruhan : %.2f\n", rataAll);

        sc.close();
    }
}