package models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class CredencialJson {
    @JsonProperty("credentials")
    private Map<String, Credencial> credenciales;

    public Map<String, Credencial> getCredenciales() {
        return credenciales;
    }

}
