class Bank_Account {
    int accountNo;
    String userName;
    String email;
    String accountType;
    int accountBalance;

    
    public Bank_Account(int accountNo, String userName, String email, String accountType, int accountBalance) {
        this.accountNo = accountNo;
        this.userName = userName;
        this.email = email;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
    }

    
    public void displayAccountDetails() {
        System.out.println("Account No " + accountNo + " is having " + accountBalance + " Rs. in account");
    }

    
    public String getAccountDetails() {
        return "Account No " + accountNo + " is having " + accountBalance + " Rs. in account";
    }
}
public class p3 {
    public static void main(String[] args) {
        Bank_Account ba1 = new Bank_Account(101, "Arjun", "arjun@.com", "SA", 15);
        Bank_Account ba2 = new Bank_Account(102, "Dhairya", "DM@.COM", "CA", 12222);

        ba1.displayAccountDetails();
        String ans = ba2.getAccountDetails();
        System.out.println(ans); 
    }
}