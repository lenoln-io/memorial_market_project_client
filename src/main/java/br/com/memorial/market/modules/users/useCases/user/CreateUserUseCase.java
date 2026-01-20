package br.com.memorial.market.modules.users.useCases.user;

import br.com.memorial.market.exceptions.ConflictException;
import br.com.memorial.market.modules.users.dto.AuthManagerDTO;
import br.com.memorial.market.modules.users.entities.UsersEntity;
import br.com.memorial.market.modules.users.repositories.UserRepository;
import br.com.memorial.market.modules.users.services.UsernameGeneratorService;
import br.com.memorial.market.providers.JWTProvider;
import br.com.memorial.market.security.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateUserUseCase {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordService passwordService;

    @Autowired
    private UsernameGeneratorService usernameGeneratorService;

    @Autowired
    private JWTProvider jwtProvider;

    @Autowired
    private UsersEntity userEntity;

    public UsersEntity execute(AuthManagerDTO authManagerDTO) {
        //Verifica se o usuário já existe, e se existir, emite um erro de conflito.

        var passwordGenerated = "";

        this.userRepository
                .findByEmail(
                        authManagerDTO.getEmail()
                ).ifPresent((user) -> {
                    throw new ConflictException(
                            "Usuário", user.getUsername(), user.getEmail());
                });

        if (userEntity.getUsername() == null && userEntity.getPassword() == null) {
            String usernameGenerated = usernameGeneratorService.generateUniqueUsername(
                    authManagerDTO.getFirstName(),
                    authManagerDTO.getMiddleName(),
                    authManagerDTO.getLastName()
            );

            passwordGenerated = passwordService.generateRandomPassword();
            String passwordEncrypted = passwordService.encryptPassword(passwordGenerated);

            userEntity.setPassword(passwordEncrypted);
            userEntity.setUsername(usernameGenerated);
            userEntity.setPasswordCreated(passwordGenerated);
        }

        userEntity.setEmail(authManagerDTO.getEmail());

        return this.userRepository.save(userEntity);

//        var expiresAt = Instant.now().plus(Duration.ofHours(12));
//        var token = jwtProvider.generateToken(clientEntity.getIdClient().toString(), expiresAt);
//
//        return AuthUserResponseDTO.convertToDTO(token, expiresAt.toString());
    }
}
