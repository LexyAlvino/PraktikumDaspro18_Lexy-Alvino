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
    }
}
