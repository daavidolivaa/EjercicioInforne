package es.etg.dam;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {

    private static final String[] COMANDO_PS = {"ps"};
    private static final String[] COMANDO_DF = {"df"};
    private static final String[] COMANDO_FREE = {"free"};
    private static final String FICHERO = "informe_sistema.md";

    public static void main(String[] args) throws Exception {
        String[][] comandos = {
            {"## Procesos", ejecutarProceso(COMANDO_PS)},
            {"## Disco", ejecutarProceso(COMANDO_DF)},
            {"## Memoria", ejecutarProceso(COMANDO_FREE)}
        };

        StringBuilder informe = new StringBuilder("# Informe del sistema\n\n");

        for (String[] seccion : comandos) {
            informe.append(seccion[0]).append("\n```\n")
                    .append(seccion[1]).append("```\n\n");
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(FICHERO))) {
            pw.print(informe.toString());
        }

        System.out.println("Informe generado en " + FICHERO);
    }

    public static String ejecutarProceso(String[] comando) throws Exception {
        Process p = Runtime.getRuntime().exec(comando);
        BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
        StringBuilder salida = new StringBuilder();
        String linea;
        while ((linea = br.readLine()) != null) {
            salida.append(linea).append("\n");
        }
        return salida.toString();
    }
}
