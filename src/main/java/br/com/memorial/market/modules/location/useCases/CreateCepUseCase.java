package br.com.memorial.market.modules.location.useCases;

import br.com.memorial.market.exceptions.NotFoundException;
import br.com.memorial.market.modules.location.dto.CepDTO;
import br.com.memorial.market.modules.location.exceptions.CepProcessingException;
import br.com.memorial.market.modules.location.repositories.CepRepository;
import br.com.memorial.market.modules.location.services.ViaCepService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateCepUseCase {

    private final CepRepository cepRepository;
    private final ViaCepService viaCepService;

    public CepDTO execute(String idCep) {
        if (idCep == null || idCep.trim().isEmpty()) {
            throw new IllegalArgumentException("CEP não pode ser nulo ou vazio");
        }

        var cep = this.cepRepository.findById(idCep)
                .orElseGet(() -> {
                    String idReplaced = idCep.replace("-", "");

                    if (!isValidCepFormat(idReplaced)) {
                        throw new IllegalArgumentException("Formato de CEP inválido: " + idCep);
                    }

                    log.debug("Buscando CEP {} de um serviço externo (ViaCEP API): ", idCep);
                    var cepFounded = this.viaCepService.getCep(idReplaced);

                    if (cepFounded.getCep() == null) {
                        throw new NotFoundException("CEP não encontrado: " + idCep);
                    }

                    cepFounded.setCountry("Brasil");

                    log.debug("Salvando CEP no banco de dados: {}", cepFounded);
                    return this.cepRepository.save(cepFounded);
                });

        return CepDTO.convertToDTO(cep);
    }

    private boolean isValidCepFormat(String cep) {
        return cep != null && cep.matches("\\d{8}");
    }
}
