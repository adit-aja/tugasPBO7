
package Tugas7;
import java.util.Scanner;
public class no3 {
 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Bulan lahir (1-12): ");
        int b = in.nextInt();
        System.out.print("Tanggal lahir: ");
        int t = in.nextInt();
        System.out.println("Hasil akhir = " + tebak(b, t));
    }
    static int tebak(int bulan, int tanggal) {
        int hasil = (bulan * 2 + 5) * 50;  
        hasil += tanggal;                  
        return hasil - 250;              
    }
}

