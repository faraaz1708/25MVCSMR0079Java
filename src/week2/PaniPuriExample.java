package week2;

class
ChatBandar {

    ChatBandar(){
        System.out.println("constructor is called");
    }


    int Puri;
    int Cuttlet;

    void CuttletMaking() {
        System.out.println(Puri);
    }

    void puriMaking(){
        System.out.println(Cuttlet);
    }
}

public class PaniPuriExample {
    public static void main(String[] args) {

        ChatBandar obj = new ChatBandar();
        obj.Puri = 10;
        obj.Cuttlet = 20;

        obj.CuttletMaking();
        obj.puriMaking();


    }
}