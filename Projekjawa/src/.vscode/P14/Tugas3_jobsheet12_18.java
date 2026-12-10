import java.util.Scanner;
public class Tugas3_jobsheet12_18 {
    static void inputData(String[] layanan, String[] hari, int[][] data, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            for (int h = 0; h < data[i].length; h++) {
                System.out.print("Berat " + layanan[i] + " - " + hari[h] + " (kg): ");
                data[i][h] = sc.nextInt();
            }
        }
    }
    static void tampilData(String[] layanan, int[] harga, String[] hari, int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", layanan[i], harga[i]);
            for (int h = 0; h < data[i].length; h++) {
                System.out.printf("%-10d", data[i][h]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int h = 0; h < data[idxLayanan].length; h++) {
            total += data[idxLayanan][h];
        }
        return total;
    }
    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) {
                idx = i;
            }
        }
        System.out.println("Layanan terbanyak: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idx = 0;
        int max = -1;
        for (int h = 0; h < data[0].length; h++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][h];
            }
            if (total > max) {
                max = total;
                idx = h;
            }
        }
        return idx;
    }
    static void tampilPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-14s: Rp%,d%n", layanan[i], pendapatan);
        }
        System.out.printf("Total pendapatan: Rp%,d%n", totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(layanan, hari, data, sc);

        System.out.println("\n=== DATA CUCIAN ===");
        tampilData(layanan, harga, hari, data);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        tampilLayananTertinggi(layanan, data);
        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println("\n=== PENDAPATAN ===");
        tampilPendapatan(layanan, harga, data);
        sc.close();
    }
}