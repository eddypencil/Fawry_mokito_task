package example.account;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class AccountManagerTest {

    @Test
    void givenCustomerWithSufficientBalance_whenWithdraw_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

        // Act
        String result = am.withdraw(c, 500);

        // Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(500, c.getBalance());
    }

    @Test
    void testDeposit() {
        AccountManager am = new AccountManagerImpl();

        Customer c = new Customer();
        c.setBalance(1000);

        am.deposit(c, 100);

        assertThat(c.getBalance()).isEqualTo(1100);
    }


    @Test
    void testWithdraw_whenSufficientBalance_thenSucceed() {

        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

        c.setBalance(100);
        String result = am.withdraw(c, 50);
        assertThat(result).isEqualTo("success");
        assertThat(c.getBalance()).isEqualTo(50);
    }

    @Test
    void testWithdraw_whenInsufficientBalance_thenFail() {

        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

       c.setBalance(100);
        String result = am.withdraw(c, 150);
        assertThat(result).isEqualTo("insufficient account balance");
    }

    @Test
    void testWithdraw_whenCreditAllowedAndNotExceededMax_thenSucceed() {
        AccountManager am = new AccountManagerImpl();
        Customer c = new Customer();
        c.setBalance(1000);

        c.setBalance(100);
        c.setCreditAllowed(true);
        String result = am.withdraw(c, 150);
        assertThat(result).isEqualTo("success");
        assertThat(c.getBalance()).isEqualTo(-50);
    }



}
