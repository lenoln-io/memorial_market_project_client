package br.com.memorial.market.modules.users.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenUserDTO {

    private String access_token;
    private String expires_at;

    public static TokenUserDTO convertToDTO(String access_token, String expires_at) {
        return TokenUserDTO.builder()
                .access_token(access_token)
                .expires_at(expires_at)
                .build();
    }
}
