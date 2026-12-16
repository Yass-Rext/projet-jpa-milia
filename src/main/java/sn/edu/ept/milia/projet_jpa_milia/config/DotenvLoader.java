package sn.edu.ept.milia.projet_jpa_milia.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Charge le fichier {@code .env} dans les propriétés système avant le démarrage
 * de Spring Boot.
 *
 * <p>Les variables déjà présentes dans l'environnement du système ou dans les
 * propriétés JVM gardent la priorité : le {@code .env} ne les écrase jamais.
 * Le chemin peut être surchargé avec {@code DOTENV_PATH} ou
 * {@code -Ddotenv.path=...}.</p>
 */
public final class DotenvLoader {

    private DotenvLoader() {
    }

    public static void load() {
        Path path = Path.of(resolvePath());
        if (!Files.isRegularFile(path)) {
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (String rawLine : lines) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                if (line.startsWith("export ")) {
                    line = line.substring("export ".length()).trim();
                }

                int separator = line.indexOf('=');
                if (separator <= 0) {
                    continue;
                }

                String key = line.substring(0, separator).trim();
                String value = cleanValue(line.substring(separator + 1));

                if (System.getenv(key) == null && System.getProperty(key) == null) {
                    System.setProperty(key, value);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Impossible de lire le fichier .env : " + path, exception);
        }
    }

    private static String resolvePath() {
        String configured = System.getProperty("dotenv.path");
        if (configured == null || configured.isBlank()) {
            configured = System.getenv("DOTENV_PATH");
        }
        return configured == null || configured.isBlank() ? ".env" : configured;
    }

    private static String cleanValue(String rawValue) {
        String value = rawValue.trim();
        boolean doubleQuoted = value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"");
        boolean singleQuoted = value.length() >= 2 && value.startsWith("'") && value.endsWith("'");

        if (doubleQuoted || singleQuoted) {
            return value.substring(1, value.length() - 1);
        }

        int commentIndex = value.indexOf(" #");
        return commentIndex >= 0 ? value.substring(0, commentIndex).trim() : value;
    }
}
