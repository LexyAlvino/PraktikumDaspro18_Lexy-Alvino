import java.lang.module.ModuleDescriptor.Builder;

public class PengunjungKafe18 {
    static void daftarPengunjung(String... namaPengunjung){
        System.out.println("Daftar pengunjung");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
        daftarPengunjung("Adi");
        daftarPengunjung("Doni", "Eti","Galih") ; 
        
    }
}