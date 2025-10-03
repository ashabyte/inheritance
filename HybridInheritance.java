interface Terbang {
    void terbang();
}

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Burung extends Hewan implements Terbang {
    public void terbang() {
        System.out.println("Burung bisa terbang");
    }
}

class Elang extends Burung {
    void berburu() {
        System.out.println("Elang berburu mangsa");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        Elang eagle = new Elang();
        eagle.makan();//dari Hewan
        eagle.terbang();//dari interface
        eagle.berburu();//milik sendiri
    }
}