
package Tugas7;

    
public class no6 {
    public static void main(String[] args) {
       Civitas s = new Civitas("adit","mahasiswa");
       s.tampil();
    }
}
class Civitas{
    String nama, status;
Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
}
class Dosen extends Civitas {
    Dosen(String nama){
        super(nama, "Dosen Fakultas Teknik");
    }
}
class Mahasiswa extends Civitas {
    Mahasiswa(String nama){
        super(nama, "Mahasiswa Fakultas Teknik");
    }
}
class Staff extends Civitas{
    Staff(String nama){
        super(nama, "Staff Fakultas Teknik");
    }
}
 void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
 }

