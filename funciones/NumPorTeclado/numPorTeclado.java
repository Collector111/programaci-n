package funciones.NumPorTeclado;
import java.util.Scanner;

public class numPorTeclado {
    public static int[] tablaTeclado(){
        Scanner leer=new Scanner(System.in);
        int[] tablaTeclado = new int[10];
        for (int i = 0; i < tablaTeclado.length; i++){
            System.out.println("Introduce un numero :");
            tablaTeclado[i]=leer.nextInt();
        }
       return tablaTeclado;
    }
    public static void mostrarEntradaReves(int[] tablaTeclado){
        for (int i=tablaTeclado.length-1;i>=0; i--){
            System.out.println(tablaTeclado[i]);
        }
    }
    public static void main(String[] args) {
        int[] tablateclado = tablaTeclado();
        mostrarEntradaReves(tablateclado);
    }
}