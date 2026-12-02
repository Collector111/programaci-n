package funciones.TablasAlturas;
import java.util.Scanner;

public class TablasAlturas {
    public static double[] tablaAlturas(int tamano){
        Scanner leer = new Scanner(System.in);
        double[] tablaAlturas = new double[tamano];
        for (int i=0; i<tablaAlturas.length; i++){
            System.out.println("Ingresa las alturas en el orden en el que introducira los nombres :");
            tablaAlturas[i] = leer.nextDouble();
        }
        return tablaAlturas;
    }
    public static String[] Nombres(int tamano){
        Scanner leer = new Scanner(System.in);
        String[] nombres = new String[tamano];
        for (int i=0; i<nombres.length; i++){
            System.out.println("Introduce los nombres en el mismo orden q las alturas :");
            nombres[i] = leer.nextLine();
        }
        return nombres;
    }
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double alturita;
        double alturalink=0.0;
        String nombrelink="";
        int pos=0;
        int tamano = leer.nextInt();
        double[]tablaalturas=tablaAlturas(tamano);
        String[]nombres=Nombres(tamano);

        System.out.println("Introduce una altura :");
        alturita = leer.nextDouble();

        for (int i=0; i<tablaalturas.length; i++){
            if (tablaalturas[i]<alturita){
                tablaalturas[i]=alturalink;
                pos=i;
            }else {
                System.out.println("No hay una altura mas baja q esa");
            }
        }
        for (int i=0; i<nombres.length; i++){
            if (i==pos){
                nombrelink=nombres[i];
            }
        }
        System.out.println("La persona mas alta es "+nombrelink+" y su altura es "+alturalink);
    }
}