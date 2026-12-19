package week4;
class HOD {
    void event() {
        System.out.println("there is no event");
    }
}
class principal extends HOD {
    void event() {
        System.out.println("there is no event");
    }
}
public class polymorphismEx2 {
    static void main(String[] args) {
        HOD obj = new principal();
        obj.event();

    }
}
