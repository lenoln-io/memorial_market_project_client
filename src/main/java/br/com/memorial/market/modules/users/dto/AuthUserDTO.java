package br.com.memorial.market.modules.users.dto;

import lombok.*;

import java.util.UUID;

@Getter @Setter
@AllArgsConstructor
@Builder
public class AuthUserDTO {

    private String username;
    private String email;
    private String password;

}
