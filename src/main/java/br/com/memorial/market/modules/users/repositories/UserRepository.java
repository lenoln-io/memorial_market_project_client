package br.com.memorial.market.modules.users.repositories;

import br.com.memorial.market.modules.users.dto.AuthUserDTO;
import br.com.memorial.market.modules.users.dto.AuthUserResponseDTO;
import br.com.memorial.market.modules.users.dto.ProfileUserResponseDTO;
import br.com.memorial.market.modules.users.entities.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UsersEntity, UUID> {

    String FIND_PROFILE_DETAILS_QUERY = """
             SELECT new br.com.memorial.market.modules.users.dto.ProfileUserResponseDTO (
               u.idUser,\s
               u.username,\s
               u.email,\s
               u.passwordCreated,\s
               u.avatar,\s
               c.idClient,\s
               c.firstName,\s
               c.middleName,\s
               c.lastName,\s
               c.nickname,\s
               c.cpf,\s
               c.contactPhone,\s
               cep.cep,\s
               cep.logradouro,\s
               a.number,\s
               a.complement,\s
               cep.bairro,\s
               cep.localidade,\s
               cep.uf,\s
               cep.country)\s
               FROM UsersEntity u\s
               LEFT JOIN u.client c\s
               LEFT JOIN c.address a\s
               LEFT JOIN a.cep cep\s
               WHERE u.idUser = :idUser
            \s""";

    String CUSTOM_FIND_USER = """
            SELECT new br.com.memorial.market.modules.users.dto.AuthUserResponseDTO (
               u.idUser,\s
               u.password,\s
               c.idClient)\s
               FROM UsersEntity u\s
               LEFT JOIN u.client c\s
               WHERE (u.username = :username OR u.email = :email)
            \s""";

    @Query(CUSTOM_FIND_USER)
    Optional<AuthUserResponseDTO> findByUsernameOrEmail(@Param("username") String username, @Param("email") String email);

    Optional<UsersEntity> findByUsername(String username);

    Optional<UsersEntity> findByEmail(String email);

    @Query(FIND_PROFILE_DETAILS_QUERY)
    Optional<ProfileUserResponseDTO> findProfileDetailsByIdUser(@Param("idUser") UUID idUser);

    boolean existsByUsername(String username);
}
