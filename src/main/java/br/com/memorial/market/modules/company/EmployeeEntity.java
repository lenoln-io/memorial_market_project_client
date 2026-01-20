package br.com.memorial.market.modules.company;

import br.com.memorial.market.modules.location.AddressesEntity;
import br.com.memorial.market.modules.users.entities.UsersEntity;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "employees")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeEntity {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_employee")
    private UUID idEmployee;

    private String cpf;
    private Double salary;

    @Column(name = "hire_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime hireAt;

    @Column(name = "contact_phone")
    private String contactPhone;

    @OneToOne
    @JoinColumn(name = "address_id", updatable = false, insertable = false)
    private AddressesEntity addressId;

    @OneToOne
    @JoinColumn(name = "user_id", updatable = false, insertable = false)
    private UsersEntity userId;


}
