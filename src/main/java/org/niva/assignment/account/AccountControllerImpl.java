package org.niva.assignment.account;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
public class AccountControllerImpl implements AccountController {

    private final AccountService accountService;

    public AccountControllerImpl(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public List<Account> list() {
        return accountService.list();
    }

    @Override
    public ResponseEntity<Account> create(@RequestBody Account account) {
        return accountService.create(account)
                .map(acc -> ResponseEntity
                        .created(URI.create(REQUEST_MAPPING + "/" + acc.getId()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .lastModified(acc.getCreatedAt().toEpochMilli())
                        .body(acc))
                .orElse(ResponseEntity.badRequest().build());
    }

    @Override
    public ResponseEntity<Account> getById(@PathVariable String id) {
        return accountService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
