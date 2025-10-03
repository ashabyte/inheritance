import java.util.Scanner;

//Interface pertama
interface Kamera {
    void ambilFoto();
}

//Interface kedua  
interface Musik {
    void putarMusik();
}

//Class Handphone mengimplementasikan DUA interface (Multiple Inheritance)
class Handphone implements Kamera, Musik {
    //Implementasi method dari interface Kamera
    public void ambilFoto() {
        System.out.println("📸 Mengambil foto... Cheese!");
    }
    
    //Implementasi method dari interface Musik
    public void putarMusik() {
        System.out.println("🎵 Memutar musik... dari Sheila on 7!");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Handphone hp = new Handphone();
        
        while (true) {
            System.out.println("     PILIH FUNGSI SMARTPHONE    ");
            System.out.println("1. 📷 Gunakan Kamera");
            System.out.println("2. 🎵 Putar Musik"); 
            System.out.println("0. ❌ Keluar");
            System.out.print("Masukkan pilihan Anda: ");
            
            int pilihan = scanner.nextInt();
            
            if (pilihan == 0) {
                System.out.println("Terima kasih!👋");
                break;
            }
            
            System.out.println("      HASIL    ");
            switch (pilihan) {
                case 1:
                    hp.ambilFoto();//method dari interface kamera
                    break;
                case 2:
                    hp.putarMusik();//method dari interface musik
                    break;
                default:
                    System.out.println("❌ Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
}