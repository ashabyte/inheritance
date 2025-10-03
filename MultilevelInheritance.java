import java.util.Scanner;

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Mamalia extends Hewan {
    void menyusui() {
        System.out.println("Mamalia menyusui anaknya");
    }
}

class Platipus extends Mamalia {
    void bertelur() {
        System.out.println("Platipus bertelur");
    }
    
    void racun() {
        System.out.println("Platipus memiliki racun di kaki belakang");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Platipus platipus = new Platipus();
        
        while (true) {
            System.out.println("      PILIH AKSI PLATIPUS    ");
            System.out.println("1. 🍽️  Makan");
            System.out.println("2. 🥛 Menyusui");
            System.out.println("3. 🥚 Bertelur");
            System.out.println("4. ☠️  Keluarkan Racun");
            System.out.println("0. ❌ Keluar");
            System.out.print("Masukkan pilihan Anda: ");
            
            int pilihan = scanner.nextInt();
            
            if (pilihan == 0) {
                System.out.println("Sampai jumpa! 👋");
                break;
            }
            
            System.out.println("      HASIL    ");
            switch (pilihan) {
                case 1:
                    platipus.makan();//dari class Hewan
                    break;
                case 2:
                    platipus.menyusui();//dari class Mamalia
                    break;
                case 3:
                    platipus.bertelur();//dari class Platipus
                    break;
                case 4:
                    platipus.racun();//dari class Platipus
                    break;
                default:
                    System.out.println("❌ Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
}