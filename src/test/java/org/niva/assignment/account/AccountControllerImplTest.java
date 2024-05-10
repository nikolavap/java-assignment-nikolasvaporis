package org.niva.assignment.account;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatusCode;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AccountControllerImplTest {

    private final AccountService accountService = mock(AccountService.class);

    private final AccountControllerImpl accountController = new AccountControllerImpl(accountService);

    @Test
    void list() {
        List<Account> accounts = List.of(
                new Account("an id", new BigDecimal("12.98"), Instant.now().minusSeconds(1000)),
                new Account("some id")
        );
        when(accountService.list())
                .thenReturn(accounts);

        var response = accountController.list();

        assertEquals(accounts, response);
    }

    @Test
    void getById_accountDoesNotExist() {
        String id = "id";
        when(accountService.getById(id))
                .thenReturn(Optional.empty());

        var response = accountController.getById(id);

        assertEquals(HttpStatusCode.valueOf(404), response.getStatusCode());
    }

    @Test
    void getById_accountExists() {
        String id = "id";
        Account account = new Account(id, new BigDecimal("76.43"), Instant.now());
        when(accountService.getById(id))
                .thenReturn(Optional.of(account));

        var response = accountController.getById(id);

        assertEquals(HttpStatusCode.valueOf(200), response.getStatusCode());
        assertEquals(account, response.getBody());
    }
}