//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Hucha miHucha = new Hucha();
        System.out.println("Ahorrado = " + miHucha.consultar());
        miHucha.meterDinero(20);
        System.out.println("Ahorrado = " + miHucha.consultar());

    }
}