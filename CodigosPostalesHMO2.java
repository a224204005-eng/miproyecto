import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CodigosPostalesHMO2 {
    public static void main(String[] args) {
        String archivoCSV = "codigos_postales_hmo.csv";

        Map<String, Integer> conteoPorCP = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCSV))) {
            String linea;
            boolean primeraLinea = true; 

            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] datos = linea.split(",");
                if (datos.length < 2) continue;

                String codigoPostal = datos[1].trim();

               
                conteoPorCP.put(codigoPostal, conteoPorCP.getOrDefault(codigoPostal, 0) + 1);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        
        for (Map.Entry<String, Integer> entrada : conteoPorCP.entrySet()) {
            System.out.println("Código postal: " + entrada.getKey()
                    + " - Número de asentamientos: " + entrada.getValue());
        }
    }
}
