public class main26 {
    public static void main(String[] args) {
        Homeloan myobj= new Homeloan(4000, 25);
        myobj.displayBank();
        myobj.displayLoan();
        myobj.displayHomeloan();
    }
    
}
class Bank{
     int interest;
        Bank(){
             interest=400;
    }
    void displayBank(){
        System.out.println("belongs to loan");
    }

}
class Loan extends Bank{
    int p, t;
    Loan(int p,int t){
        this.p = p;
        this.t=t;
    }
    void displayLoan(){
        System.out.println("principle"+p+"time"+t);
    }
}
class Homeloan extends Loan{
    Homeloan(int p,int t){
        super(p,t);

    }
    void displayHomeloan(){
        System.out.println("the interest of bank"+(p*interest *t/100));
    }
}

