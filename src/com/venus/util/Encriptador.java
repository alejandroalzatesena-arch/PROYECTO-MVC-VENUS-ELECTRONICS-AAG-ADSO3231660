package com.venus.util;

import java.security.MessageDigest;

/**
 *
 * Clase de utilidad para convertir una senha en texto
 * a su version SHA-256 (un codigo irreversible de 64 caracteres).
 *
 * Las senhas nunca se guardan en texto plano en la BD.
 *
 * Ejemplo:
 *   "admin123"  -->  "240be518fabd2724..."
 */
public class Encriptador {

    // Constructor privado: no se puede instanciar, solo se usan sus metodos estaticos
    private Encriptador() {}

    /**
     * Convierte una senha  a SHA-256.
     * Devuelve el hash en formato hexadecimal
     */
    public static String hashSHA256(String contrasena) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(contrasena.getBytes("UTF-8"));

            // Aca se hace la conversion de  los bytes a hexadecimal
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al encriptar la contrasena: " + e.getMessage());
        }
    }
}
