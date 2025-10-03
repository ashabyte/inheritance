class Tumbuhan {
    void tumbuh() {
        System.out.println("Tumbuhan sedang tumbuh");
    }
}

class Bunga extends Tumbuhan {
    void mekar() {
        System.out.println("Bunga sedang mekar");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Bunga b = new Bunga();
        b.tumbuh();//diwarisi dari Tumbuhan
        b.mekar();//method sendiri
    }
}