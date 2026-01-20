package br.com.memorial.market.modules.shopping.entities;

import br.com.memorial.market.modules.users.entities.ClientsEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SalesEntity {

    @Id
    @Column(name = "id_sale", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idSale;

    @Column(name = "total")
    private Double total;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne
    @JoinColumn(name = "cart_id", updatable = false, insertable = false)
    private CartEntity cartId;

    @OneToOne    @JoinColumn(name = "client_id", updatable = false, insertable = false)
    private ClientsEntity clientId;

   /* @OneToOne
    @JoinColumn(name = "employee_id", updatable = false, insertable = false)
    private AddressesEntity employeeId;*/

}
