package br.com.memorial.market.modules.users.controllers;

import br.com.memorial.market.exceptions.ConflictException;
import br.com.memorial.market.modules.users.dto.AuthUserDTO;
import br.com.memorial.market.modules.users.dto.AuthManagerDTO;
import br.com.memorial.market.modules.users.useCases.client.CreateClientUseCase;
import br.com.memorial.market.modules.users.useCases.user.AuthUserUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class AuthUserController {

    @Autowired
    private CreateClientUseCase createClientUseCase;

    @Autowired
    private AuthUserUseCase authUserUseCase;

    @PostMapping("/register")
    public ResponseEntity<Object> createUser(@Valid @RequestBody AuthManagerDTO authManagerDTO) {
        try {
            var result = this.createClientUseCase.execute(authManagerDTO);
            return ResponseEntity.ok().body(result);
        } catch (ConflictException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody AuthUserDTO authUserDTO) {
        try {
            var result = this.authUserUseCase.execute(authUserDTO);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

}
