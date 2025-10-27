//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class Main {
    public static void main(String[] args) {
        Terrestre camioneta = new Terrestre(100, 250);
        System.out.println("=== Camioneta ===");
        camioneta.imprimir();
        camioneta.acelerar(50);
        System.out.println("Nueva velocidad actual = " + camioneta.velocidadActual);
        System.out.println("Revoluciones = " + camioneta.calcularRevolucionMotor(1200, 2));
        camioneta.frenar(80);
        camioneta.imprimir();

        System.out.println();
        Acuatico motoAcuatico = new Acuatico(50, 110);
        System.out.println("=== Moto Acuática ===");
        motoAcuatico.imprimir();
        System.out.println("Revoluciones = " + motoAcuatico.calcularRevolucionMotor(1200, 2));
        motoAcuatico.recomendarVelocidad(20);
        motoAcuatico.acelerar(40);
        motoAcuatico.frenar(70);
        motoAcuatico.imprimir();
    }
}
