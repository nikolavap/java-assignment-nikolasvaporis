package org.niva.assignment.account;

import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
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
    void create_serviceReturnsEmpty() {
        Account account = new Account("some_id", new BigDecimal("12.98"), Instant.now());
        when(accountService.create(account))
                .thenReturn(Optional.empty());

        var response = accountController.create(account);

        assertThat(response.getStatusCode())
                .isEqualTo(HttpStatusCode.valueOf(400));
    }

    @Test
    void create_serviceSucceeds() {
        Account account = new Account("some_id", new BigDecimal("12.98"), Instant.now());
        when(accountService.create(account))
                .thenReturn(Optional.of(account));

        var response = accountController.create(account);

        assertThat(response.getStatusCode())
                .isEqualTo(HttpStatusCode.valueOf(201));
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.getLocation())
                .isEqualTo(URI.create(AccountController.REQUEST_MAPPING + "/" + account.getId()));
        assertThat(headers.getContentType())
                .isEqualTo(MediaType.APPLICATION_JSON);
        assertThat(headers.getLastModified())
                .isCloseTo(account.getCreatedAt().toEpochMilli(), Offset.offset(1000L));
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