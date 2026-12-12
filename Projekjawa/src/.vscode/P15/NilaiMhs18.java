import java.util.Scanner;

public class NilaiMhs18 {

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double NA;
        NA = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return NA;
    }

    static String tentukanStatus(double NA) {
        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, status;
        double kuis, uts, uas, tugas, totalTugas, rataTugas, NA;
        int t, jumlahMhs, jumlahLulus, jumlahTidakLulus;
        char lagi;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;
        lagi = 'y';

        while (lagi == 'y') {
            System.out.print("Masukkan nama : ");
            nama = sc.nextLine();

            do {
                System.out.print("Nilai Kuis : ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS : ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS : ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            totalTugas = 0;
            for (t = 1; t <= 5; t++) {
                do {
                    System.out.print("Nilai Tugas ke-" + t + " : ");
                    tugas = sc.nextDouble();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas = totalTugas + tugas;
            }
            rataTugas = totalTugas / 5;

            NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(NA);

            System.out.println("Nama   : " + nama);
            System.out.println("NA     : " + NA);
            System.out.println("Status : " + status);
            System.out.println();

            jumlahMhs = jumlahMhs + 1;
            if (status.equals("LULUS")) {
                jumlahLulus = jumlahLulus + 1;
            } else {
                jumlahTidakLulus = jumlahTidakLulus + 1;
            }

            System.out.print("Tambah mahasiswa? (y/t) : ");
            lagi = sc.next().charAt(0);
            sc.nextLine();
        }

        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
    }
}