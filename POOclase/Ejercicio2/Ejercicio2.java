package POOclase.Ejercicio2;
public class Ejercicio2 {
    //public static String ganador(double[] tiempos, String[] nombres, double[] penalizaciones, double[] total) {
    public static String ganador(RegistroDeportivo[] datos) {
        int posMin = 0;
        for (int i = 1; i < datos.length; i++) {
            if (datos[i].total() < datos[posMin].total()) {
                posMin = i;
            }
        }
        return datos[posMin].nombre;
    }
}
