/*
 * Author: Alysson Guaman
 * Fecha y Versión: 26/10/2025 Versión 1.0
 * Descripción: Esta clase denominada Acuatico representa un vehículo que se desplaza por agua.
 * Hereda de Vehiculo e implementa las interfaces Motor y Vela, permitiendo tanto propulsión
 * mecánica como por viento. Contiene métodos para recomendar velocidad y calcular revoluciones.
 */

public class Acuatico extends Vehiculo implements Motor, Vela {

    public Acuatico(int velocidadActual, int velocidadMaxima) {
        super(velocidadActual, velocidadMaxima);
    }

    /** Acelera respetando la velocidad máxima. */
    @Override
    public void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad;
        if (vel > velocidadMaxima) {
            System.out.println("Supera la velocidad máxima permitida.");
        } else {
            velocidadActual = vel;
        }
    }

    /** Frena sin permitir valores negativos. */
    @Override
    public void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa.");
        } else {
            velocidadActual = vel;
        }
    }

    /** Implementación de Motor. */
    @Override
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return fuerza * radio;
    }

    /** Implementación de Vela. */
    @Override
    public void recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 80 || velocidadViento < 10) {
            // Condición insegura: detiene el vehículo
            velocidadActual = 0;
            System.out.println("Viento inadecuado. Deteniendo embarcación.");
        } else {
            System.out.println("Viento adecuado. Mantén velocidad moderada.");
        }
    }

    @Override
    public void imprimir() {
        System.out.println("Tipo: Acuático");
        super.imprimir();
    }
}


