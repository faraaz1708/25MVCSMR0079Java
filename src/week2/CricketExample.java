package week2;

class Cricket {
    int over;

    void bowling() {
        System.out.printf("bumrah is bowling");
    }
}

public class CricketExample {
    public static void main(String[] args) {

        Cricket obj = new Cricket();

        obj.over = 20;
        obj.bowling();

    }
}