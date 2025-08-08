package org.example.authcore.dto;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class RegisterRequest {
    @NotNull
    @Size(min=3)
    @Column(name = "login")
    private String username;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
