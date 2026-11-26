
package Tugas7;

public class no4 {
    public static void main(String[] args) {
        SumpahPemuda s = new SumpahPemuda("adit");
        s.show();
    }
}
  class SumpahPemuda{
     String nama;
    SumpahPemuda( String nama){
        this.nama=nama;
    }
    void show(){
        System.out.println("nama saya :"+this.nama);
    }
  }


