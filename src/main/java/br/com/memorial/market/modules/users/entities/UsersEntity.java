package br.com.memorial.market.modules.users.entities;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@Service
public class UsersEntity {

    @Column(name = "id_user")
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idUser;

    private String username;

    @Email(message = "Formato de email inválido")
    private String email;

    @Length(min = 8, max = 100, message = "A senha deve ter pelo menos 8 caracteres.")
    private String password;

    @Column(name = "password_created")
    private String passwordCreated;

    @ColumnDefault(value = "/avatar/profile.png")
    private String avatar;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Nullable
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @OneToOne(mappedBy = "user")
    private ClientsEntity client;
    /*@OneToMany
    @JoinColumn(name = "profile_id", updatable = false, insertable = false)
    private Set<ProfilesAccessEntity> profilesEntity = new HashSet<>();

    @Column(name = "profile_id")
    private Long profileId;*/

}
