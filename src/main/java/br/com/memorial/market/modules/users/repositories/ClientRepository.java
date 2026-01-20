package br.com.memorial.market.modules.users.repositories;

import br.com.memorial.market.modules.users.entities.ClientsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClientRepository extends JpaRepository<ClientsEntity, UUID>{
}
