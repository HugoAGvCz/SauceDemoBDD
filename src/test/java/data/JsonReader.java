package data;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.CredencialJson;

import java.io.File;
import java.io.IOException;

public class JsonReader {
    private static final String credencialesPath = "src/test/resources/data/credenciales.json";

    public static CredencialJson obtenerCredenciales() {
        final ObjectMapper objectMapper = new ObjectMapper();

        try {
            return objectMapper.readValue(new File(credencialesPath), CredencialJson.class);
        } catch (IOException ioException) {
            throw new RuntimeException(ioException.getLocalizedMessage());
        }
    }
}
