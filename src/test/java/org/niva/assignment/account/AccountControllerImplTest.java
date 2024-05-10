package org.niva.assignment.account;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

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
}