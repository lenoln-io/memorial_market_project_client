package br.com.memorial.market.modules.location.repositories;

import br.com.memorial.market.modules.location.CepsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CepRepository extends JpaRepository<CepsEntity, String> {

}
