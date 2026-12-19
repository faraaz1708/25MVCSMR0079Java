package week4;
class  Mat{
    int add(int a,int b) {
        return a + b;
    }
    int add(int a,int b,int c) {
        return a + b + c;
    }
}
public class compiletimeEx {
    static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10,20));//30
        System.out.println(obj.add(10, 20, 30));//60
    }
}
