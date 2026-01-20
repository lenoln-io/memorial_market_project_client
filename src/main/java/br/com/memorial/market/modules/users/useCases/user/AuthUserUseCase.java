package br.com.memorial.market.modules.users.useCases.user;

import br.com.memorial.market.modules.users.dto.AuthUserDTO;
import br.com.memorial.market.modules.users.dto.TokenUserDTO;
import br.com.memorial.market.modules.users.repositories.UserRepository;
import br.com.memorial.market.providers.JWTProvider;
import br.com.memorial.market.security.PasswordService;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class AuthUserUseCase {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordService passwordService;

    @Autowired
    private JWTProvider jwtProvider;

    public TokenUserDTO execute(AuthUserDTO authUserDTO) throws AuthenticationException {

        //Verifica se o usuário existe
        var user = this.userRepository.findByUsernameOrEmail(authUserDTO.getUsername(), authUserDTO.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("Usuário/Senha incorreta"));

        //Verifica se as senhas são iguais.
        if (!passwordService.verifyPassword(authUserDTO.getPassword(), user.getPassword())) {
            throw new AuthenticationException("Usuário/Senha incorreta");
        }

        //Gera o token com tempo de expiração de 12 horas se a senha não for incorreta.
        var expiresAt = Instant.now().plus(Duration.ofHours(12));
        var token = jwtProvider.generateToken(user.getIdUser().toString(), user.getIdClient().toString(), expiresAt);

        return TokenUserDTO.convertToDTO(token, expiresAt.toString());
    }

}
