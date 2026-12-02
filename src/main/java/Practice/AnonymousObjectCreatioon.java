package Practice;


import io.cucumber.java.en_scouse.An;

class SBIBank {
    Double bankBalance;
    String username;
    private String balance;
    static final String name;

    static {
        name = "Abhijit";
    }

    public SBIBank(String username) {
        this.username = username;
    }

    public void display(){
        System.out.println(name);
    }

    public String showBalance(double balance) {
        this.bankBalance = balance;
        String mess = "The user "+username+" Bank balance is : "+this.bankBalance;
        return mess;
    }
}

public class AnonymousObjectCreatioon {
    public static void main(String[] arg) {
        String mess = new SBIBank("Abhiijt").showBalance(1150000);
        System.out.println(SBIBank.name);
        System.out.println(mess);
    }

    public void getMethod(){
        System.out.println(SBIBank.name);
    }
}
