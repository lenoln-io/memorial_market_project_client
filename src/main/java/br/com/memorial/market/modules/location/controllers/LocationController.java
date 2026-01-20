package br.com.memorial.market.modules.location.controllers;

import br.com.memorial.market.modules.location.AddressesEntity;
import br.com.memorial.market.modules.location.dto.CepDTO;
import br.com.memorial.market.modules.location.repositories.AddressRepository;
import br.com.memorial.market.modules.location.repositories.CepRepository;
import br.com.memorial.market.modules.location.services.ViaCepService;
import br.com.memorial.market.modules.location.useCases.CreateCepUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/address")
public class LocationController {

    @Autowired
    private CreateCepUseCase createCepUseCase;

    @Autowired
    private ViaCepService viaCepService;

    @PostMapping("/cep")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<Object> getOrCreate(@RequestBody String idCep) {
        try {

            var result = this.createCepUseCase.execute(idCep);
            return ResponseEntity.ok().body(result);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}
