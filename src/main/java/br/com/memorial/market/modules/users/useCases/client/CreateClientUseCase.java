package br.com.memorial.market.modules.users.useCases.client;

import br.com.memorial.market.modules.users.dto.AuthManagerDTO;
import br.com.memorial.market.modules.users.entities.ClientsEntity;
import br.com.memorial.market.modules.users.repositories.ClientRepository;
import br.com.memorial.market.modules.users.useCases.user.CreateUserUseCase;
import br.com.memorial.market.providers.JWTProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateClientUseCase {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CreateUserUseCase createUserUseCase;

    @Autowired
    private JWTProvider jwtProvider;

    @Autowired
    private ClientsEntity clientEntity;

    public ClientsEntity execute(AuthManagerDTO authManagerDTO) {

        clientEntity.setFirstName(authManagerDTO.getFirstName());
        clientEntity.setMiddleName(authManagerDTO.getMiddleName());
        clientEntity.setLastName(authManagerDTO.getLastName());

        var userCreated = this.createUserUseCase.execute(authManagerDTO);

        clientEntity.setUserId(userCreated.getIdUser());

        return this.clientRepository.save(clientEntity);

//        var expiresAt = Instant.now().plus(Duration.ofHours(12));
//        var token = jwtProvider.generateToken(userEntity.getIdUser().toString(), expiresAt);
//
//        AuthUserResponseDTO.convertToDTO(token, expiresAt.toString());
    }
}
