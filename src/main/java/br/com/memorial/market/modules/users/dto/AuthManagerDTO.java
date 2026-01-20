package br.com.memorial.market.modules.users.dto;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthManagerDTO {

    private String firstName, middleName, lastName;

    @Email(message = "Formato de email inválido")
    private String email;

}
