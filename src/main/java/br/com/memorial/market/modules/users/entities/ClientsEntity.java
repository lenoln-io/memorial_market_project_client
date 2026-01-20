package br.com.memorial.market.modules.users.entities;

import br.com.memorial.market.modules.location.AddressesEntity;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "clients")
@NoArgsConstructor
@AllArgsConstructor
@Service
public class ClientsEntity {

    @Column(name = "id_client")
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idClient;

    @NotBlank(message = "O primeiro nome não pode estar em branco.")
    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @NotBlank(message = "O último nome não pode estar em branco.")
    @Column(name = "last_name")
    private String lastName;

    @Nullable
    private String nickname;

    private String cpf;

    @Column(name = "contact_phone")
    private String contactPhone;

    @Column(name = "address_id")
    private UUID addressId;

    @Column(name = "user_id")
    private UUID userId;

    @OneToOne
    @JoinColumn(name = "address_id", referencedColumnName = "id_address", updatable = false, insertable = false)
    private AddressesEntity address;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id_user", updatable = false, insertable = false)
    private UsersEntity user;

}