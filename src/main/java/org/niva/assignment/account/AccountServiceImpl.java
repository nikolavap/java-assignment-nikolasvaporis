package org.niva.assignment.account;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<Account> list() {
        return accountRepository.findAll();
    }

    @Override
    public Optional<Account> create(Account account) {
        try {
            Objects.requireNonNull(account);
            validateId(account.getId());
            fillNullFields(account);
            return Optional.of(accountRepository.save(account));
        } catch (NullPointerException | IllegalArgumentException | OptimisticLockingFailureException ex) {
            return Optional.empty();
        }
    }

    private void fillNullFields(Account account) {
        if (account.getId() == null) {
            account.setId(UUID.randomUUID().toString());
        }
        if (account.getBalance() == null) {
            account.setBalance(BigDecimal.ZERO);
        }
        if (account.getCreatedAt() == null) {
            account.setCreatedAt(Instant.ofEpochSecond(Instant.now().getEpochSecond()));
        }
    }

    private void validateId(String id) throws IllegalArgumentException {
        if (id != null && (id.isBlank() || accountRepository.existsById(id))) {
            throw new IllegalArgumentException("id is invalid");
        }
    }

    @Override
    public Optional<Account> getById(String id) {
        return accountRepository.findById(id);
    }
}
