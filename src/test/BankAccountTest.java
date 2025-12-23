
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
class BankAccountTest {
private BankAccount account;

@BeforeEach
    public void setup(){
    account = new BankAccount(2000,"9876543456789");
}

@Test
    public void testDeposit(){
    account.deposit(1000);
    assertEquals(3000,account.getAccountBalance(),0.01);
}

    @Test
    public void testWithdraw(){
        account.withdraw(1000);
        assertEquals(1000,account.getAccountBalance(),0.01);
    }


}