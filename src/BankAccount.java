public class BankAccount {
    private double accountBalance;
    private String accountNum;
    private static int nextAccountCount = 0;
    public static final double interestRate = 8.5;

    // Default Constructor
    public BankAccount(){
        this.accountBalance  = 0.0;
        this.accountNum = "09876534567890987654567892001";
        nextAccountCount ++;
    }

    // Parameterize Constructor
    public BankAccount(double accountBalance,String accountNum){
      this.accountBalance = accountBalance;
      this.accountNum = accountNum;
      nextAccountCount ++;
    }

    // Create Getters and Setters

    // Getters
    public double getAccountBalance(){
        return this.accountBalance;
    }

    public void getAccountNumber(){
        System.out.println(accountNum);
    }

    // Setters
    public void deposit(double amount){
        this.accountBalance += amount;
    }

    public synchronized void withdraw(double amount){
        if( accountBalance > amount){
            this.accountBalance -= amount;
        }else{
            System.out.println("Insufficient Fund!");
        }
    }

    // class / static methods
    public static int getNextAccountCount (){
        return nextAccountCount;
    }

    // method overloading
    public void deposit(double amount,boolean isBonus){
        if(isBonus){
            this.accountBalance += amount + (amount * 0.15);
        }
    }

}
