// Abstract Class (IS-A)
public abstract class Customer {
    protected String name;
    protected String accountId;

   public Customer (String name,String accountId){
     this.name = name;
     this.accountId = accountId;
   }

   public Customer(){
       this(null,null);
   }

  public abstract double getAccountId(String accountId);

}

// Interfaces (CAN-DO)

interface Finance{
    public abstract double deposit(double amount);
    public abstract double withdraw(double amount);
}

interface Security{
    public abstract void setMultiFactorAuth(boolean isMFANeed);
}

interface Actions extends Finance, Security{
}

class Kids extends Customer implements Actions{
    Kids(){
        super();
    }
    @Override
   public double getAccountId(String accountId){
   return 9.9;
    }

    @Override
    public double deposit(double amount){
        return 9.9;

    };

    @Override
    public double withdraw(double amount){
        return 9.9;
    };

    @Override
    public  void setMultiFactorAuth(boolean isMFANeed){

    };


}
