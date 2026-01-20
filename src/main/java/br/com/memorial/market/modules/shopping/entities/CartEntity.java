package br.com.memorial.market.modules.shopping.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "cart")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CartEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_cart", nullable = false)
    private String idCart;

    @Column(name = "subtotal")
    private Double subtotal;

    private Double amount;

    @OneToMany
    @JoinColumn(name = "product_id", updatable = false, insertable = false)
    private Set<ProductsEntity> productEntity;

    @Column(name = "product_id")
    private UUID productId;

}
