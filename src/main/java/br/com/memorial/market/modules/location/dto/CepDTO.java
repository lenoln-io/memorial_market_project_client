package br.com.memorial.market.modules.location.dto;

import br.com.memorial.market.modules.location.CepsEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CepDTO {

    private String idCep;
    private String street;
    private String neighborhood;
    private String city;
    private String state;
    private String country;

    public static CepDTO convertToDTO(CepsEntity cep) {
        return CepDTO.builder()
                .idCep(cep.getCep())
                .street(cep.getLogradouro())
                .neighborhood(cep.getBairro())
                .city(cep.getLocalidade())
                .state(cep.getUf())
                .country(cep.getCountry())
                .build();
    }


}
