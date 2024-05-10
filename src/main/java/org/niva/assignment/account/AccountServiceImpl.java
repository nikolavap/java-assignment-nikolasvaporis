package org.niva.assignment.account;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public Optional<Account> getById(String id) {
        return accountRepository.findById(id);
    }
}
