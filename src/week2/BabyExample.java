package week2;

class baby {
    String name;
    int age;

    baby(String name) {
        this.name = name;
    }

    void cry() {
        System.out.printf("baby is crying");
    }

}

public class BabyExample {
    public static void main(String[] args) {

        baby obj = new baby("rakesh");
        System.out.println(obj.name);
    }
}