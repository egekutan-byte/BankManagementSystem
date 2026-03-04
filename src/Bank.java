//What does a constructor do?
//A constructor is a special block of code that is called
//when an object of a class is created.
//What is the difference between static and non-static methods in Java?
//Static methods belong to the class itself,meaning they are shared among all
//instances of the class.Non-static methods belong to the specific object instance
//,meaning each object has its own seperate copy of the attributes.
public class Bank{
    private static BankAccount[] bankAccounts;

    public static BankAccount findAccount(long iban){
        for (int i = 0; i < bankAccounts.length; i++) {
            if(iban==bankAccounts[i].getIban()){
                return bankAccounts[i];
            }
        }
        return null;
    }
    public static void main(String[] args) {
        Bank.bankAccounts[0]=a1;
        BankAccount a1=new BankAccount("Ege",58796545789L,1907);
        BankAccount a2=new BankAccount("Deniz",26598745632L,1903);
        BankAccount.sendMoney(26598745632L,58796545789L,500);
       // BankAccount.sendMoney(26598745632L,58796545789L,500);
    }
}

class BankAccount{
    private String ownerName;
    private long iban;
    private int balance=0;

    public BankAccount(String ownerName, long iban, int balance) {
        int length=(int) (Math. log10(iban) + 1);
        this.ownerName = ownerName;
        this.balance = balance;
        if(length==11){
            this.iban=iban;
        }else{
            System.err.println("The iban number must have 11 digits!");
            this.iban=0;
        }
    }

    public String getOwnerName() {return ownerName;}
    public void setOwnerName(String ownerName) {this.ownerName = ownerName;}
    public long getIban() {return iban;}
    public void setIban(long iban) {this.iban = iban;}
    public int getBalance() {return balance;}
    public void setBalance(int balance) {this.balance = balance;}

    public void deposit(int amount){
        setBalance(getBalance()+amount);
    }

    public void withdraw(int amount){
        if(getBalance()>=amount){
            setBalance(getBalance()-amount);
        }else{
            System.err.println("You dont have enough money for withdraw!");
        }
    }



    public static void sendMoney(long targetIban, long senderIban, int amount){
        if(amount> Bank.findAccount(senderIban).getBalance()){
            System.err.println("Insufficient balance!");
            return;
        }
        if(Bank.findAccount(targetIban)==null){
            System.err.println("There is no bank account with this iban number!");
            return;
        }
        Bank.findAccount(senderIban).withdraw(amount);
        Bank.findAccount(targetIban).deposit(amount);
        System.out.println("Money transfer has been completed!");




    }

    public void displayAccountInfo(){
        System.out.println("Owner name:"+getOwnerName());
        System.out.println("IBAN:"+getIban());
        System.out.println("Balance of the account:"+getBalance());
    }




}