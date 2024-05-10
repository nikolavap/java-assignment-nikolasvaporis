package org.niva.assignment.account;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Tag(name = "account controller")
@RequestMapping("/api/v1/account")
public interface AccountController {

    @Operation(summary = "Retrieves a list of accounts")
    @ApiResponse(responseCode = "200", description = "a list of accounts",
            content = { @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Account.class)) })
    @GetMapping
    List<Account> list();

    @Operation(summary = "Retrieves an account")
    @ApiResponse(responseCode = "200", description = "account found",
            content = { @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Account.class)) })
    @ApiResponse(responseCode = "404", description = "account not found",
            content = @Content)
    @GetMapping("/{id}")
    ResponseEntity<Account> getById(@Parameter(description = "id of the account") String id);
}
