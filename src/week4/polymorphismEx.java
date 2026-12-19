package week4;
class keerthanaDad {
    void laddu() {
        System.out.println("keerthanaDad won");
    }
}
class keerthana extends keerthanaDad {
    void laddu() {
        System.out.println("keerthana won");
    }
    void  jumka() {
        System.out.println("jumkaa");
    }
}
public class polymorphismEx {
    static void main(String[] args) {
        keerthanaDad obj = new keerthana();
        obj.laddu();
    }
    void jumka() {
        System.out.println("jumkaa");
    }
}


/*
keerthanaDad obj = new keerthana();
Reference              actual obj

polymorphism -2 types
compileTime polymorphism (method overloading)
runtime polymorphism (method riding)
 */