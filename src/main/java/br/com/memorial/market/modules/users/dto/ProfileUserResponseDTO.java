package br.com.memorial.market.modules.users.dto;

import lombok.*;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ProfileUserResponseDTO {

    private UUID id;
    private String username;
    private String email;
    private String passwordCreated;
    private String avatar;

    private UUID clientId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String nickname;
    private String cpf;
    private String contactPhone;

    private String cepId;
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;
    private String country;
}
