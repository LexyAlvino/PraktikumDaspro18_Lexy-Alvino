import java.util.Scanner;

public class pegawai18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Masukkan jumlah pegawai : ");
        int jmlPegawai = sc.nextInt();
        sc.nextLine();

        int [][] jamKerja = new int[jmlPegawai][5];
        int total;
        String nama[] = new String[jmlPegawai];
        int totalSemua=0;
        int totalHari[] = {0,0,0,0,0};
        int hariTertinggi=0;

        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("Masukkan nama pegawai ke " + (i+1) + " : ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.println("Jam kerja hari ke " + (j+1) + " : ");
                jamKerja[i][j] = sc.nextInt();
                if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    j--;
                }
            }
            sc.nextLine();
        }

        for (int i = 0; i < jmlPegawai; i++) {
            int maks = cariJamTerbanyak(jamKerja[i]);
            total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
                totalHari[j] += jamKerja[i][j];
            }
            String status = tentukanStatu(total);

            System.out.println("Nama pegawai : " + nama[i]);
            System.out.println("Jam terbanyak dalam sehari : " + maks);
            System.out.println("Total jam kerja : " + total);
            System.out.println("Status : " + status);
            System.out.println();

            totalSemua += total;
        }
        
        for (int h = 1; h < 5; h++) {
            if (totalHari[h] > totalHari[hariTertinggi]) {
                hariTertinggi = h;
            } 
        }

        System.out.println("Total jam kerja seluruh pegawai : " + totalSemua);
        for (int h = 0; h < 5; h++) {
            System.out.println("Total hari ke-" + (h+1) + " : " + totalHari[h]);
        }
        System.out.println("Hari dengan jam kerja tertinggi : hari ke-" + (hariTertinggi + 1));
    }

    static int cariJamTerbanyak(int jamKerja[]){
        int maks;
        maks = jamKerja[0];
        for (int k = 1; k < jamKerja.length; k++) {
            if (jamKerja[k] > maks) {
                maks = jamKerja[k];
            }
        }
        return maks;
    }

    static String tentukanStatu(int total){
        String pesan;
        if (total > 40) {
            pesan = "LEMBUR";
        } else {
            pesan = "TIDAK LEMBUR";
        }
        return pesan;
    } 
}