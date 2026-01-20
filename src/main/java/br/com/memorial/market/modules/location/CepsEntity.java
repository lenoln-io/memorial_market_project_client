package br.com.memorial.market.modules.location;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ceps")
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CepsEntity {

    @Id
    @Column(name = "id_cep")
    private String cep;

    @Column(name = "street")
    private String logradouro;

    @Column(name = "neighborhood")
    private String bairro;

    @Column(name = "city")
    private String localidade;

    @Column(name = "state")
    private String uf;

    @Column(name = "country")
    private String country;

}
