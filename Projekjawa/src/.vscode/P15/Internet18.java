import java.util.Scanner;

public class Internet18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hasilUji[] = new double[5];
        int ujiGagal=0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Hasil uji ke " + (i+1) + " (MBPS) : ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] < 0) {
                System.out.println("Ulangi!");
                i--;
                continue;
            }
            if (hasilUji[i] == 0) {
                ujiGagal++;
            }
        }
        System.out.println("Jumlah uji gagal         : " + ujiGagal);
        System.out.println("Rata rata semua uji coba : " + hitungRataRata(hasilUji, ujiGagal));
        System.out.println("Status internet          :" + tentukanStatus(hitungRataRata(hasilUji, ujiGagal)));
    }    
    static double hitungRataRata(double[] hasilUji, int ujiGagal){
        double total=0;
        int JumlahBerhasil=hasilUji.length - ujiGagal;

        for (double nilai : hasilUji) {
            total+= nilai;
        }
        if (JumlahBerhasil == 0) {
            return 0;
        }
        double rata = total/JumlahBerhasil;
        return rata;
    }
    static String tentukanStatus(double rata){
        String pesan;
        if (rata >= 20) {
            pesan = "Layak";
        } else {
            pesan = "Tidak Layak";
        }
        return pesan;
    }
}