package funcionesclase.contraseña;
import java.util.Scanner;
public class contrasena {
    public static boolean adivina(){
        Scanner leer=new Scanner(System.in);
        String secreto=Cripto.secreto(9);
        String respuesta="";
        int intentos=3;

        do {
            intentos-=1;
            System.out.println("Introduce la contraseña: ");
            respuesta=leer.nextLine();
        } while (secreto!=respuesta && intentos>0);

        return true;
    }
}
