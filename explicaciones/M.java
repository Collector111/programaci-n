package explicaciones;

public class M{
    public static void main(String[] args){
        double[] array= new double[3];
        double menor=0.0;
        int posmin;

        for (int i = 0; i < array.length; i++){
            if (array[i]>menor){
                posmin=i;
                menor=array[i];
            }


        }
        String[] nombres= new String[3];
        nombres[posmin];
    }
}