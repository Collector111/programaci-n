package funcionesclase.contraseña;
import java.util.Random;


public class Cripto {
    public static String secreto(int semilla) {
        //#region palabras
        String[] palabras = {
            "mundo", "verde", "cielo", "playa", "reloj", "fuego", 
            "llave", "nubes", "carta", "lucha", "camino", "ventana",
            "estrella", "bosque", "sonrisa", "pintura", "música", 
            "silencio", "aventura", "recuerdo", "libertad", "montaña", 
            "semilla", "cristal", "palabra", "travesía", "horizonte", 
            "mariposa", "caminata", "amanecer", "reflejo", "susurro", 
            "destino", "naranja", "tormenta", "brillante", "caminante", 
            "estaciones", "melodía", "fotografía" };
        //#endregion
        int posAzar = new Random(semilla).nextInt(palabras.length);
        return  palabras[posAzar];
    }

}
