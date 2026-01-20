package br.com.memorial.market.providers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

@Component
public class JWTProvider {

    @Value("${api.security.token.secret}")
    private String secretKey;

    private Algorithm algorithm;

    //Função para gerar o token
    public String generateToken(String idUser, String keyId,Instant expiresAt) {

        algorithm = Algorithm.HMAC256(secretKey);

        return JWT.create()
                .withIssuer("MarketAPI")
                .withSubject(idUser)
                .withKeyId(keyId)
                .withExpiresAt(expiresAt)
                .withClaim("roles", List.of("CLIENT"))
                .sign(algorithm);

    }

    public DecodedJWT verifyToken(String token) {

        algorithm = Algorithm.HMAC256(secretKey);

        try {
            return JWT.require(algorithm)
                    .build()
                    .verify(token);
        } catch (JWTVerificationException e) {
            return null;
        }

    }

    //Obtém as permissões do tipo de função dada ao usuário
    public Collection<SimpleGrantedAuthority> getGrantsFromRolesToken(String token) {

        var decodedJWT = JWT.decode(token);
        var roles = decodedJWT.getClaim("roles").asList(Object.class);
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toString().toUpperCase()))
                .toList();

    }

}
