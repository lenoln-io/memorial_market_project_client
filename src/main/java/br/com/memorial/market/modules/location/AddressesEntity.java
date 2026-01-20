package br.com.memorial.market.modules.location;

import br.com.memorial.market.modules.users.entities.ClientsEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "addresses")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddressesEntity {

    @Id
    @Column(name = "id_address")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idAddress;

    private String number;
    private String complement;

    @Column(name = "cep_id")
    private String cepId;

    @ManyToOne
    @JoinColumn(name = "cep_id", referencedColumnName = "id_cep", insertable = false, updatable = false)
    private CepsEntity cep;

    @OneToOne(mappedBy = "address")
    private ClientsEntity client;

}
