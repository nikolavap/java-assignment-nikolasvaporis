package org.niva.assignment.account;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AccountControllerImpl.class)
class AccountControllerImplWebMvcTest {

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
        mockMvc.perform(get(AccountController.REQUEST_MAPPING))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(expected)));
    }

    @Test
    void create_idBlank() throws Exception {
        mockMvc.perform(post(AccountController.REQUEST_MAPPING)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"id\":\"\",\"balance\":162.98,\"createdAt\":\"2024-03-15T10:45:19Z\"}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void create_success() throws Exception {
        String id = "DFVdlj49";
        Account account = new Account(id, new BigDecimal("162.98"), Instant.parse("2024-03-15T10:45:19Z"));
        when(accountService.create(account))
                .thenReturn(Optional.of(account));
        mockMvc.perform(post(AccountController.REQUEST_MAPPING)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"id\":\"" + id + "\",\"balance\":162.98,\"createdAt\":\"2024-03-15T10:45:19Z\"}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(header().string("Location", AccountController.REQUEST_MAPPING + "/" + id));
    }

    @Test
    void getById_accountDoesNotExist() throws Exception {
        mockMvc.perform(get(AccountController.REQUEST_MAPPING + "/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getById_accountExists() throws Exception {
        when(accountService.getById(account.getId()))
                .thenReturn(Optional.of(account));

        mockMvc.perform(get(AccountController.REQUEST_MAPPING + "/" + account.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string(objectMapper.writeValueAsString(account)));
    }
}