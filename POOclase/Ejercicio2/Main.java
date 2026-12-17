package POOclase.Ejercicio2;
public class Main {

    public static void main(String[] args) {
        double[] tiempos = {1.5, 1.48, 2.06, 1.50, 1.69, 2.06, 1.88, 1.92};
        double[] penalizaciones = {0.10, 0.20, 0.00, 0.00, 0.00, 0.04, 0.00, 0.60};
        String[] nombres = {"Aitor", "Felisa", "Jonay", "Ester","Ángela", "Tomás", "Óscar", "Taida"};
        double[] totales = new double[tiempos.length];

        RegistroDeportivo[] datos = new RegistroDeportivo[8];
        for (int i = 0; i < datos.length; i++) {
            datos[i] = new RegistroDeportivo();
            datos[i].nombre = nombres[i];
            datos[i].tiempo = tiempos[i];
            datos[i].penalizacion = penalizaciones[i];
        }

        System.out.println("\nGANADOR/A: "
                + Ejercicio2.ganador(datos) + "\n");
        System.out.println("TOTALES");
        for (int i = 0; i < datos.length; i++) {
            System.out.printf("%5.2f\n", datos[i].total());
        }
        // for (RegistroDeportivo x : datos) {
        //     System.out.println(x.total());
        // }
    }
}
