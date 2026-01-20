package br.com.memorial.market.modules.location.repositories;

import br.com.memorial.market.modules.location.AddressesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AddressRepository extends JpaRepository<AddressesEntity, UUID> {

}
