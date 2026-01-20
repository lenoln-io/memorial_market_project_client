package br.com.memorial.market.modules.location.services;

import br.com.memorial.market.modules.location.CepsEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class ViaCepService {

    public CepsEntity getCep(String idCep) {
        try {
            URL url = new URL("https://viacep.com.br/ws/" + idCep + "/json/");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();

            conexao.setRequestMethod("GET");
            conexao.disconnect();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conexao.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(response.toString(), CepsEntity.class);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
