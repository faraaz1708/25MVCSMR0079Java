package week3;
class student {
    int id;
    String name;
    public student() {

    }
    public student(int id,String name){
        this.id = id;
        this.name = name;
        System.out.println(id);
    }
}

public class studentex {
    static void main(String[] args) {
        student obj = new student(10,"Ram");


    }

}
