package br.com.memorial.market.security;

import br.com.memorial.market.providers.JWTProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;

@Component
public class FilterSecurity extends OncePerRequestFilter {

    @Autowired
    private JWTProvider jwtProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException {

        SecurityContextHolder.clearContext(); // More efficient than setting null
        String header = request.getHeader("Authorization");

        if (header == null) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = null;
        try {
            token = removeBearerFromHeader(header);
            DecodedJWT tokenVerified = jwtProvider.verifyToken(token);
            String subjectToken = tokenVerified.getSubject();
            String keyIdToken = tokenVerified.getKeyId();

            // Combine operations to reduce method calls
            request.setAttribute("id_user", subjectToken);
            request.setAttribute("id_client", keyIdToken);
            Collection<SimpleGrantedAuthority> grants = jwtProvider.getGrantsFromRolesToken(token);

            SecurityContextHolder.getContext().setAuthentication(
                    new UsernamePasswordAuthenticationToken(subjectToken, null, grants)
            );

            filterChain.doFilter(request, response);
        } catch (Exception e) {
            handleAuthenticationError(response, token);
        }
    }

    private void handleAuthenticationError(HttpServletResponse response, String token) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        String expirationDate = JWT.decode(token).getExpiresAt().toString();

        String errorJson = String.format(
                "{\"error\": \"Token expirado\", \"message\": \"Sua sessao expirou em: %s\"}",
                expirationDate
        );

        response.getWriter().write(errorJson);
    }

    private String removeBearerFromHeader(String header) {
        return header.replace("Bearer ", "");
    }
}
