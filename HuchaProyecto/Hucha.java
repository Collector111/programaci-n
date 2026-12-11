public class Hucha {
    private int dinero;
    private static String moneda="€";
    private boolean estaRota;

    public void meterDinero(int dinero){
        if(estaRota)
            throw new RuntimeException("La Hucha esta rota");
        if(dinero<0)
            throw new RuntimeException("El dinero no puede ser negativo");
        this.dinero += dinero;
    }
    public String consultar() {
        return dinero+moneda;
    }
    public int romper(){
        estaRota=true;
        return dinero;
    }

    public static void cambiarMoneda(){
        if(moneda.equals("€")){
            moneda="$";
        }else {
            moneda="€";
        }
    }
}
