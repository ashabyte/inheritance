import java.util.Scanner;

public class HierarchicalInheritance {

    //Kelas Hewan
    static class Hewan {
        void bernapas() {
            System.out.println("Hewan sedang bernapas.");
        }
    }

    //Kelas turunan Gajah
    static class Gajah extends Hewan {
        void semburAir() {
            System.out.println("Gajah menyemburkan air dengan belalainya.");
        }
    }

    //Kelas turunan LumbaLumba
    static class LumbaLumba extends Hewan {
        void berenang() {
            System.out.println("Lumba-lumba sedang berenang.");
        }
        void sonar() {
            System.out.println("Lumba-lumba menggunakan sonar untuk berkomunikasi.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gajah gajah = new Gajah();
        LumbaLumba lumba = new LumbaLumba();
        
        while (true) {
            System.out.println("      PILIH HEWAN:    ");
            System.out.println("1. 🐘 Gajah");
            System.out.println("2. 🐬 Lumba-lumba");
            System.out.println("0. ❌ Keluar");
            System.out.print("Masukkan pilihan: ");
            
            int pilihan = scanner.nextInt();
            
            if (pilihan == 0) {
                System.out.println("Terima kasih!👋");
                break;
            }
            
            switch (pilihan) {
                case 1:
                    System.out.println("    AKSI GAJAH    ");
                    gajah.bernapas();
                    gajah.semburAir();
                    break;
                case 2:
                    System.out.println("    AKSI LUMBA-LUMBA   ");
                    lumba.bernapas();
                    lumba.berenang();
                    lumba.sonar();
                    break;
                default:
                    System.out.println("❌Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
}