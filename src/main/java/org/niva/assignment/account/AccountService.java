package org.niva.assignment.account;

import java.util.List;
import java.util.Optional;

public interface AccountService {

    List<Account> list();

    Optional<Account> create(Account account);

    Optional<Account> getById(String id);
}
