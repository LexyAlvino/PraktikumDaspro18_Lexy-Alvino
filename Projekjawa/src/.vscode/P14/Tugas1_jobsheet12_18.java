import java.util.Scanner;

public class Tugas1_jobsheet12_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double total;
        int s, t;

        System.out.println("============= MENU =============");
        System.out.println("0. Keluar");
        System.out.println("1. Hitung Luas persegi");
        System.out.println("2. Hitung volume kubus");
        System.out.println("3. Hitung Luas permukaan kubus");
        System.out.println("4. Hitung volume limas persegi");
        System.out.println("================================");
        System.out.print("Silakan pilih menu : ");
        int menu = sc.nextInt();

        switch (menu) {
            case 0:
                System.out.println("Keluar Menu, terimakasih!");
                break;
            case 1:
                System.out.print("Masukkan panjang sisi : ");
                s = sc.nextInt();
                total=luasPersegi(s);
                System.out.println("Luas persegi : " + total);
                break;
            case 2:
                System.out.print("Masukkan panjang sisi : ");
                s = sc.nextInt();
                total=volumeKubus(s);
                System.out.println("Volume kubus : " + total);
                break;
            case 3:
                System.out.print("Masukkan panjang sisi : ");
                s=sc.nextInt();
                total = luasPermukaanKubus(s);
                System.out.println("Lupas Permukaan : " + total);
                break;
            case 4:
                System.out.print("Masukkan panjang sisi alas : ");
                s = sc.nextInt();
                System.out.print("Masukkan panjang tinggi : ");
                t = sc.nextInt();
                total = (double) volumeLimasPersegi(s, t);
                System.out.println("Volume Limas Persegi : " + total);
                break;
            default:
                System.out.println("Tidak tersedia");
                break;
        }
    }
    static int luasPersegi(int s){
        return s*s;
    }
    static int volumeKubus(int s){
        return s*s*s;
    }
    static int luasPermukaanKubus(int s){
        return 6*s*s;
    }
    static double volumeLimasPersegi(int s, int t){
        return (double) luasPersegi(s)*t/3;
    }
}
