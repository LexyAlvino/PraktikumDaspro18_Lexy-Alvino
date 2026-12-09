import java.util.Scanner;

public class kafe18 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung){
        System.out.println();
        System.out.println("Selamat Datang " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon sebesar 10% untuk setiap pemebelian");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
            
        }
        System.out.println("======= MENU RESTO =======");
        System.out.println("1. Kopi Hitam - Rp. 15.000");
        System.out.println("2. Cappucino - Rp. 20.000");
        System.out.println("3. Latte - Rp. 22.000");
        System.out.println("4. Teh Tarik - Rp. 12.000");
        System.out.println("5. Roti Bakar - Rp. 10.000");
        System.out.println("6. Mie Goreng - Rp. 18.000");
        System.out.println("6. Mie Goreng - Rp. 18.000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang anda inginkan!");

        
    }
    public static void main(String[] args) {
        int jam;
        boolean member;
        String nama;

        Scanner sc = new  Scanner(System.in);

        System.out.print("Masukkan nama anda : ");
        nama = sc.nextLine();

        System.out.print("Apakah anda member? (true/false) : ");
        member = sc.nextBoolean();

        System.out.print("Jam berapa jam kunjung anda?");
        jam = sc.nextInt(); 

        Menu(nama, member, jam);
         System.out.print("\nMasukkan nomor menu yang ingin dipesan : ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan : ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalharga18(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan anda : Rp. " + totalBayar);
    }
    public static int hitungTotalharga18(int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000,20000, 2200, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
}
