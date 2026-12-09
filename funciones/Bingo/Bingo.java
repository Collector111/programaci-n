package funciones.Bingo;
import java.util.Random;

public class Bingo {
    public static int[] crearBingo(){
        int[] bingo = new int[91];
        int num=1;
        for (int i = 0; i < bingo.length; i++) {
            bingo[i]=num;
            num++;
        }
        return bingo;
    }
    public static int[][] crearNuevoJugador(){
        Random aleatorio = new Random();
        int[][] jugador = new int[3][9];
        for (int i = 0; i < jugador.length; i++) {
            for (int j = 0; j < jugador[i].length; j++) {
                jugador[i][j]= aleatorio.nextInt(1,90);
            }
        }
        return jugador;
    }
    //creacion de jugador y de bingo lista ahora falta el sacar y eliminar el numero del bingo para luego tacharlo en los jugadores
}