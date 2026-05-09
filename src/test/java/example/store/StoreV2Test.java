package example.store;

import example.account.AccountManager;
import example.account.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class StoreV2Test {

    @Test
    void test() {
        // Arrange
        AccountManager accountManager = mock(AccountManager.class);
        when(accountManager.withdraw(any(), anyInt())).thenReturn("success");
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(4);
        Customer customer = new Customer();

        // Act
        store.buy(product, customer);

        // Assert
        Assertions.assertEquals(3, product.getQuantity());
    }


    @Test
    void shouldThrowErrorWhenOutOfStock() {

        AccountManager accountManager = mock(AccountManager.class);

        Store store = new StoreImpl(accountManager);

        Product product = new Product();

        Customer customer = new Customer();

        product.setQuantity(0);
        assertThatThrownBy(() -> store.buy(product, customer))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Product out of stock");

    }


    @Test
    void shouldThrowErrorWhenBalanceNotEnough() {

        AccountManager accountManager = mock(AccountManager.class);
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        Customer customer = new Customer();

        product.setQuantity(10);
        when(accountManager.withdraw(customer, product.getPrice()))
                .thenReturn("Fail");
        assertThatThrownBy(() -> store.buy(product, customer))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Payment failure: Fail");


    }



}
