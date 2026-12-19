package week4;
class  faraazdad {
    int height() {
        return 510;
    }
}
class faraaz extends faraazdad{
    int height() {
        return 6;
    }

}

public class familyex {
    static void main(String[]args) {
        faraaz obj = new faraaz();
        System.out.println(obj.height());
    }

    static void main() {


    }
}
