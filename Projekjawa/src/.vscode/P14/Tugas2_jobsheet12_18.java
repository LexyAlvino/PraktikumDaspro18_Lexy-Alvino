import java.util.Scanner;

public class Tugas2_jobsheet12_18 {
    
    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idx = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\n--- Data Setoran ---");
        tampilSetoran(setoran);

        System.out.println("\n--- Saldo Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.printf("Nasabah ke-%d: Rp%,.0f%n", i + 1, saldo);
        }

        System.out.println("\nTotal setoran: " + totalSetoran(setoran) + " kg");

        int idx = nasabahTerbanyak(setoran);
        System.out.println("Setoran terbanyak: nasabah ke-" + (idx + 1) + " (" + setoran[idx] + " kg)");

        sc.close();
    }
}