import java.lang.module.ModuleDescriptor.Builder;

public class PengunjungKafe18 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Adi");
        daftarPengunjung(3, "Doni", "Eti","Galih") ; 

        int total1 = hitungTotalBelanja(15000);
        System.out.println("Total 1 item  : Rp. " + total1);

        int total3 = hitungTotalBelanja(15000, 20000, 22000);
        System.out.println("Total 3 item  : Rp. " + total3);

        int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);
        System.out.println("Total 5 item  : Rp. " + total5);
    }
    static int hitungTotalBelanja(int... harga){
        
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    
        }
    }