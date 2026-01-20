package br.com.memorial.market.modules.location.useCases;

import br.com.memorial.market.modules.location.AddressesEntity;
import br.com.memorial.market.modules.location.repositories.AddressRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateAddressUseCase {

    private AddressRepository addressRepository;

    public void execute(AddressesEntity addressEntity) {

    }
}
