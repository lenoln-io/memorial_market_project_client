package br.com.memorial.market.modules.users.services;

import br.com.memorial.market.modules.users.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.text.Normalizer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class UsernameGeneratorService {

    private static final class UsernameConfig {
        static final String[] SEPARATORS = {".", "-", "_"};
        static final int MAX_RANDOM_NUMBER = 10000;
        static final int BATCH_SIZE = 10;
        static final int BUILDER_CAPACITY = 50;
    }

    private final UserRepository userRepository;
    private final SecureRandom secureRandom;
    private final UsernameBuilder usernameBuilder;
    private final UsernameCache usernameCache;

    public UsernameGeneratorService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.secureRandom = new SecureRandom();
        this.usernameBuilder = new UsernameBuilder(UsernameConfig.BUILDER_CAPACITY);
        this.usernameCache = new UsernameCache();
    }

    public String generateUniqueUsername(String firstName, String middleName, String lastName) {
        validateInputs(firstName, lastName);

        NameComponents nameComponents = new NameComponents(
                normalizeText(firstName),
                normalizeText(middleName),
                normalizeText(lastName)
        );

        return generateUsername(nameComponents);
    }

    private String generateUsername(NameComponents nameComponents) {
        // Try basic variations first
        String basicUsername = generateBasicUsername(nameComponents);
        if (basicUsername != null) {
            return basicUsername;
        }

        // Try complex variations
        String complexUsername = generateComplexUsername(nameComponents);
        if (complexUsername != null) {
            return complexUsername;
        }

        // Fallback to timestamp-based username
        return generateFallbackUsername(nameComponents);
    }

    private String generateBasicUsername(NameComponents names) {
        List<String> variations = new BasicVariationsGenerator(names, usernameBuilder).generate();
        return findFirstAvailableUsername(variations);
    }

    private String generateComplexUsername(NameComponents names) {
        List<String> variations = new ComplexVariationsGenerator(
                names,
                usernameBuilder,
                secureRandom,
                UsernameConfig.SEPARATORS,
                UsernameConfig.MAX_RANDOM_NUMBER,
                UsernameConfig.BATCH_SIZE
        ).generate();

        return findFirstAvailableUsername(variations);
    }

    private String generateFallbackUsername(NameComponents names) {
        return usernameBuilder.clear()
                .append(names.firstName())
                .append(names.lastName())
                .append("-")
                .append(System.currentTimeMillis())
                .toString();
    }

    private String findFirstAvailableUsername(List<String> variations) {
        return variations.stream()
                .filter(username -> !isUsernameTaken(username))
                .findFirst()
                .map(username -> {
                    usernameCache.cache(username);
                    return username;
                })
                .orElse(null);
    }

    private boolean isUsernameTaken(String username) {
        return usernameCache.contains(username) || userRepository.existsByUsername(username);
    }

    private void validateInputs(String firstName, String lastName) {
        Objects.requireNonNull(firstName, "First name cannot be null");
        Objects.requireNonNull(lastName, "Last name cannot be null");
    }

    private String normalizeText(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase()
                .trim()
                .replaceAll("\\s+", "");
    }
}

// Supporting classes
record NameComponents(String firstName, String middleName, String lastName) {
    boolean hasMiddleName() {
        return middleName != null && !middleName.isEmpty();
    }
}

class UsernameBuilder {
    private final StringBuilder builder;

    UsernameBuilder(int capacity) {
        this.builder = new StringBuilder(capacity);
    }

    UsernameBuilder clear() {
        builder.setLength(0);
        return this;
    }

    UsernameBuilder append(Object value) {
        builder.append(value);
        return this;
    }

    @Override
    public String toString() {
        return builder.toString();
    }
}

class UsernameCache {
    private final ConcurrentHashMap<String, Boolean> cache = new ConcurrentHashMap<>();

    void cache(String username) {
        cache.put(username, true);
    }

    boolean contains(String username) {
        return cache.containsKey(username);
    }
}

class BasicVariationsGenerator {
    private final NameComponents names;
    private final UsernameBuilder builder;

    BasicVariationsGenerator(NameComponents names, UsernameBuilder builder) {
        this.names = names;
        this.builder = builder;
    }

    List<String> generate() {
        List<String> variations = new ArrayList<>();

        variations.add(builder.clear()
                .append(names.firstName())
                .append(names.lastName())
                .toString());

        variations.add(builder.clear()
                .append(names.lastName())
                .append(names.firstName())
                .toString());

        if (names.hasMiddleName()) {
            addMiddleNameVariations(variations);
        }

        return variations;
    }

    private void addMiddleNameVariations(List<String> variations) {
        variations.add(builder.clear()
                .append(names.firstName())
                .append(names.middleName())
                .append(names.lastName())
                .toString());

        variations.add(builder.clear()
                .append(names.firstName())
                .append(names.lastName())
                .append(names.middleName())
                .toString());

        variations.add(builder.clear()
                .append(names.lastName())
                .append(names.firstName())
                .append(names.middleName())
                .toString());
    }
}

class ComplexVariationsGenerator {
    private final NameComponents names;
    private final UsernameBuilder builder;
    private final SecureRandom random;
    private final String[] separators;
    private final int maxRandomNumber;
    private final int batchSize;

    ComplexVariationsGenerator(
            NameComponents names,
            UsernameBuilder builder,
            SecureRandom random,
            String[] separators,
            int maxRandomNumber,
            int batchSize) {
        this.names = names;
        this.builder = builder;
        this.random = random;
        this.separators = separators;
        this.maxRandomNumber = maxRandomNumber;
        this.batchSize = batchSize;
    }

    List<String> generate() {
        String separator = separators[random.nextInt(separators.length)];
        List<String> variations = new ArrayList<>(batchSize);

        for (int i = 0; i < batchSize; i++) {
            variations.add(generateVariation(separator));
        }

        return variations;
    }

    private String generateVariation(String separator) {
        return builder.clear()
                .append(getBaseUsername(separator))
                .append("-")
                .append(random.nextInt(maxRandomNumber))
                .toString();
    }

    private String getBaseUsername(String separator) {
        if (random.nextBoolean()) {
            return String.join(separator, names.firstName(), names.lastName());
        }
        return String.join(separator, names.lastName(), names.firstName());
    }
}
