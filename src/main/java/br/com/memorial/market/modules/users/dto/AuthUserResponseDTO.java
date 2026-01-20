package br.com.memorial.market.modules.users.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AuthUserResponseDTO {

    private UUID idUser;
    private String password;
    private UUID idClient;
}
