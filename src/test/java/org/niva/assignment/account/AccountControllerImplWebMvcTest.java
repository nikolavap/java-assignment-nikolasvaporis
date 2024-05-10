package org.niva.assignment.account;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AccountControllerImpl.class)
class AccountControllerImplWebMvcTest {

    private static final String BASE_URI = "/api/v1/account";

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    private final Account account = new Account("17", BigDecimal.TEN, Instant.ofEpochSecond(1_000_000_000));

    @Test
    void list() throws Exception {
        List<Account> expected = List.of(account);
        when(accountService.list())
                .thenReturn(expected);
        mockMvc.perform(get(BASE_URI))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(expected)));
    }

    @Test
    void getById_accountDoesNotExist() throws Exception {
        mockMvc.perform(get(BASE_URI + "/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getById_accountExists() throws Exception {
        when(accountService.getById(account.getId()))
                .thenReturn(Optional.of(account));

        mockMvc.perform(get(BASE_URI + "/" + account.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(account)));
    }
}