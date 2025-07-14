package org.niva.assignment.account;

import org.junit.jupiter.api.Test;
import org.mockito.AdditionalAnswers;
import org.springframework.dao.OptimisticLockingFailureException;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AccountServiceImplTest {

    private final AccountRepository accountRepository = mock(AccountRepository.class);

    private final AccountServiceImpl accountService = new AccountServiceImpl(accountRepository);

    @Test
    void create_inputNull() {
        assertThat(accountService.create(null)).isEmpty();
    }

    @Test
    void create_allNull() {
        Account account = new Account(null, null, null);
        when(accountRepository.existsById(any()))
                .thenReturn(false);
        when(accountRepository.save(any()))
                .then(AdditionalAnswers.returnsFirstArg());

        Optional<Account> accountOptional = accountService.create(account);
        assertThat(accountOptional).isNotEmpty();
        Account actual = accountOptional.get();
        assertThat(actual.getId()).isNotNull();
        assertThat(actual.getBalance()).isEqualTo(BigDecimal.ZERO);
        assertThat(actual.getCreatedAt()).isNotNull();
    }

    @Test
    void create_idBlank() {
        Account account = new Account("  ");

        assertThat(accountService.create(account)).isEmpty();
    }

    @Test
    void create_idExists() {
        Account account = new Account("an_id");
        when(accountRepository.existsById(account.getId()))
                .thenReturn(true);

        assertThat(accountService.create(account)).isEmpty();
    }

    @Test
    void create_repositoryThrowsException() {
        Account account = new Account("an_id");
        when(accountRepository.existsById(account.getId()))
                .thenReturn(false);
        when(accountRepository.save(account))
                .thenThrow(new OptimisticLockingFailureException("message"));

        assertThat(accountService.create(account)).isEmpty();
    }

    @Test
    void create_success() {
        Account account = new Account("an_id");
        when(accountRepository.existsById(account.getId()))
                .thenReturn(false);
        when(accountRepository.save(account))
                .thenReturn(account);

        assertThat(accountService.create(account)).contains(account);
    }

    @Test
    void create_success_with_null_fields() {
        String id = "an_id";
        Account account = new Account(id, null, null);
        when(accountRepository.existsById(account.getId()))
                .thenReturn(false);
        when(accountRepository.save(account))
                .thenReturn(account);

        Optional<Account> accountOptional = accountService.create(account);
        assertThat(accountOptional).isNotEmpty();
        Account actual = accountOptional.get();
        assertThat(actual.getId()).isEqualTo(id);
        assertThat(actual.getBalance()).isEqualTo(BigDecimal.ZERO);
        assertThat(actual.getCreatedAt()).isNotNull();
    }
}