package br.com.memorial.market.modules.users.useCases.user;

import br.com.memorial.market.modules.users.dto.ProfileUserResponseDTO;
import br.com.memorial.market.modules.users.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfileUserUseCase {

    @Autowired
    private UserRepository userRepository;

    public ProfileUserResponseDTO execute(UUID idUser) {
        return this.userRepository.findProfileDetailsByIdUser(idUser)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));


    }
}
