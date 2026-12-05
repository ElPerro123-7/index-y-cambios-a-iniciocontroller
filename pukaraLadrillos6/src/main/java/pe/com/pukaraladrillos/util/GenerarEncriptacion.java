package pe.com.pukaraladrillos.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerarEncriptacion {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    private GenerarEncriptacion() {
        // Constructor privado para clase utilitaria
    }

    public static String encriptar(String claveTextoPlano) {
        if (claveTextoPlano == null || claveTextoPlano.isBlank()) {
            return claveTextoPlano;
        }
        if (claveTextoPlano.startsWith("$2a$") || claveTextoPlano.startsWith("$2b$") || claveTextoPlano.startsWith("$2y$")) {
            return claveTextoPlano;
        }
        return encoder.encode(claveTextoPlano);
    }

    public static boolean validar(String claveIngresada, String claveGuardadaBD) {
        if (claveIngresada == null || claveGuardadaBD == null) {
            return false;
        }
        if (claveGuardadaBD.startsWith("$2a$") || claveGuardadaBD.startsWith("$2b$") || claveGuardadaBD.startsWith("$2y$")) {
            return encoder.matches(claveIngresada, claveGuardadaBD);
        }
        return claveIngresada.equals(claveGuardadaBD);
    }
    
    
}
