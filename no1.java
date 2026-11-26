// Kelas adalah cetak biru (blueprint) yang berisi atribut dan method.
//Objek adalah wujud nyata dari kelas tersebut yang dibuat (instansiasi) dengan kata kunci new.
//Saat new dijalankan, JVM mengalokasikan memori, memanggil konstruktor, lalu mengembalikan referensi objek ke variabel.
package Tugas7;


public class no1 {
    public static void main(String[] args){
        Mobil m = new Mobil();
        m.merk = "Toyota";
        m.jalan();
    }
}
    class Mobil {
    String merk;
    void jalan(){
        System.out.println(merk + " berjalan");
    }
  }