
package Tugas7;

 import java.util.Scanner;
public class no7 {
       public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama  : "); String n = in.nextLine();
        System.out.print("NPM   : "); String p = in.nextLine();
        System.out.print("Kelas : "); String k = in.nextLine();
        new Mahasiswa(n, p, k).tampil();
    }
}

 class Mahasiswa {
    String nama, npm, kelas;

    Mahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;    // this membedakan atribut dengan parameter
        this.npm = npm;
        this.kelas = kelas;
    }
    void tampil() {
        System.out.println("dan ini hasilnya");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}
