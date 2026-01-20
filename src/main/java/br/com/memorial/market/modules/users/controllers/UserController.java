package br.com.memorial.market.modules.users.controllers;

import br.com.memorial.market.modules.users.useCases.user.ProfileUserUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private ProfileUserUseCase profileUserUseCase;

    @GetMapping("/profile")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<Object> getUser(HttpServletRequest request) {
        var idUser = request.getAttribute("id_user");

        try {
            var userProfile = profileUserUseCase.execute(UUID.fromString(idUser.toString()));
            return ResponseEntity.ok().body(userProfile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
