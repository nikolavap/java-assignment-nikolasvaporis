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

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void list() throws Exception {
        List<Account> expected = List.of(new Account("17", BigDecimal.TEN, Instant.ofEpochSecond(1_000_000_000)));
        when(accountService.list())
                .thenReturn(expected);
        mockMvc.perform(get("/api/v1/account"))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(expected)));
    }

    @Test
    void getById_accountDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/v1/account/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getById_accountExists() throws Exception {
        Account account = new Account("17", BigDecimal.TEN, Instant.ofEpochSecond(1_000_000_000));
        when(accountService.getById("17"))
                .thenReturn(Optional.of(account));

        mockMvc.perform(get("/api/v1/account/17"))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(account)));
    }
}