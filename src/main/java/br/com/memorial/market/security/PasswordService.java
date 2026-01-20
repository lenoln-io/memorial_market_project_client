package br.com.memorial.market.security;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PasswordService {
    private static final String UPPERCASE_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE_CHARS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int MAX_PASSWORD_LENGTH = 10;

    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom;

    public PasswordService() {
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.secureRandom = new SecureRandom();
    }

    public String encryptPassword(String password) {
        validatePassword(password);
        //Codifica a senha e substitui o pré-fixo para tornar compatível com o hash do PHP.
        return passwordEncoder.encode(password).replace( "$2a$","$2y$");
    }

    public boolean verifyPassword(String password, String encodedPassword) {
        validateInputs(password, encodedPassword);
        return passwordEncoder.matches(password, encodedPassword);
    }

    public String generateRandomPassword() {
        StringBuilder allowedChars = new StringBuilder()
                .append(UPPERCASE_CHARS)
                .append(LOWERCASE_CHARS)
                .append(NUMBERS);

        int passwordLength = MIN_PASSWORD_LENGTH + secureRandom.nextInt(MAX_PASSWORD_LENGTH - MIN_PASSWORD_LENGTH + 1);

        // Converte string para uma de lista de caracteres e embaralha
        List<Character> chars = allowedChars.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.toList());
        Collections.shuffle(chars, secureRandom);

        // Assegura pelo menos um caracter de cada categoria
        StringBuilder password = new StringBuilder()
                .append(UPPERCASE_CHARS.charAt(secureRandom.nextInt(UPPERCASE_CHARS.length())))
                .append(LOWERCASE_CHARS.charAt(secureRandom.nextInt(LOWERCASE_CHARS.length())))
                .append(NUMBERS.charAt(secureRandom.nextInt(NUMBERS.length())));

        // Preenche o resto da senha
        for (int i = 4; i < passwordLength; i++) {
            password.append(chars.get(secureRandom.nextInt(chars.size())));
        }

        // Embaralha a senha final
        List<Character> passwordChars = password.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.toList());
        Collections.shuffle(passwordChars, secureRandom);

        return passwordChars.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    private void validatePassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
    }

    private void validateInputs(String password, String encodedPassword) {
        if (password == null || encodedPassword == null) {
            throw new IllegalArgumentException("Password and encoded password cannot be null");
        }
    }
}
