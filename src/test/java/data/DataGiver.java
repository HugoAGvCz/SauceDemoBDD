package data;

import models.Credencial;

import java.util.Map;

public class DataGiver {
    private static Map<String, Credencial> obtenerCredenciales() {
        return JsonReader.obtenerCredenciales().getCredenciales();
    }


    public static Credencial getValidCredentials() {
        return obtenerCredenciales().get("valid");
    }

    public static Credencial getLockedCredentials() {
        return obtenerCredenciales().get("locked");
    }

    public static Credencial getUnexistentCredentials() {
        return obtenerCredenciales().get("unexistent");
    }
}
