package week4;


class teashop {
    String BranchName;
    int pricepercup;
    int cupsold;
    int employees;
    teashop(String BrancName,int pricepercup,int cupsold,int employees){
        this.BranchName = BranchName;
        this.pricepercup = pricepercup;
        this.cupsold = cupsold;
        this.employees = employees;
    }
    void display(){
        System.out.println("Branch Name:" + BranchName);
        System.out.println("Price per cup:" + pricepercup);
        System.out.println("cup sold:"+ cupsold);
        System.out.println("employees:" + employees);
    }




}

public class cafe {
    public static void main(String[] args) {


    }
}