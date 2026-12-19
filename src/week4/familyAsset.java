package week4;
class Dad {
    void asset() {
        System.out.println("2500000");
    }

}
class brother extends Dad {
    void asset() {
        System.out.println("5000000");


    }
}
class sister extends Dad {
    void asset() {
        System.out.println("no_asset");

    }
}
public class familyAsset {
    static void main(String[] args) {
        Dad obj1 = new Dad();
        brother obj2 = new brother();
        sister obj3 = new sister();
        obj1.asset();
        obj2.asset();
        obj3.asset();

    }

}
