package org.niva.assignment.hello;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "hello controller")
@RestController
public class HelloController {

    @Operation(
            summary = "Returns \"hello world\""
    )
    @GetMapping("/hello")
    public String hello() {
        return "hello world";
    }
}