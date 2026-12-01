package igualamedia;
import java.util.Scanner;
public class igualamedia {
    public static int[] leerNumeros(int tamano){
        Scanner leer = new Scanner(System.in);
        int[] nums = new int[tamano];
        for(int i = 0; i < nums.length; i++){
            System.out.println("Introduce el numero que desea introducir : ");
            nums[i] = leer.nextInt();
        }
        return nums;
    }
    public static int media(int[] nums){
        int media = 0;
        int suma= 0;
        for(int i = 0; i < nums.length; i++){
            suma += nums[i];
        }
        media = suma/nums.length;
        return media;
    }
    public static void igualamedia(int media, int[] nums){
        int pos=0;
        while (pos<nums.length && nums[pos]!=media){
            pos++;
        }
        if (pos == nums.length) {
            pos = nums.length - 1;
        }
        if (nums[pos]==media){
            System.out.println("El media es "+media+" y coincide con uno de los numeros introducidos");
        }else {
            System.out.println("La media es "+media+" y no coincide con ninguno de los numeros introducidos");
        }
    }
    public static void main(String[] args) {
        int[] nums = leerNumeros(10);
        int media = media(nums);
        igualamedia(media, nums);
    }
}