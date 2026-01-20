package br.com.memorial.market.modules.shopping.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductsEntity {
    @Id
    @Column(name = "id_product", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idProduct;

    private String name;
    private String description;
    private Double price;

    @Column(name = "img_url")
    private String imgUrl;

    /*
    @ManyToOne
    @JoinColumn(name = "category_id", updatable = false, insertable = false)
    private CategoriesEntity categoryId;
    */
}
