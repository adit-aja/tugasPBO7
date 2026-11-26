
package Tugas7;


public class no5 {
    public static void main(String[] args) {
        System.out.println("5! = " + faktorial(5));
    }
      static int faktorial(int n){
        if (n <= 1) return 1;         
        return n * faktorial(n - 1);   
    }
}

