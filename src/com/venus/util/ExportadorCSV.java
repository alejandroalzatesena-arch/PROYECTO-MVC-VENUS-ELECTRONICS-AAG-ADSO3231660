package com.venus.util;

import java.io.FileWriter;
import java.io.PrintWriter;

/**
 * UTIL - ExportadorCSV
 *
 * Clase de utilidad para exportar datos de una tabla a un archivo CSV.
 * 
 */
public class ExportadorCSV {

    // Constructor privado: solo se usan sus metodos estaticos
    private ExportadorCSV() {}

    /**
     * Exporta los datos de una tabla Swing a un archivo CSV.
     *
     * @param columnas  Nombres de las columnas (encabezado)
     * @param filas     Datos de la tabla (cada fila es un Object[])
     * @param rutaArchivo  Ruta completa donde se guarda el archivo
     */
    public static void exportar(String[] columnas, Object[][] filas,
                                 String rutaArchivo) throws Exception {
        PrintWriter pw = new PrintWriter(new FileWriter(rutaArchivo));

        // Escribimos el encabezado
        pw.println(String.join(";", columnas));

        // Escribimos cada fila
        for (Object[] fila : filas) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < fila.length; i++) {
                if (i > 0) sb.append(";");
                sb.append(fila[i] != null ? fila[i].toString() : "");
            }
            pw.println(sb.toString());
        }

        pw.close();
    }
}
