
/*
 * Author: Alysson Guaman
 * Fecha y Versión: 26/10/2025 Versión 1.0
 * Descripción: Esta clase denominada Terrestre representa un vehículo que se desplaza por tierra.
 * Hereda de la clase Vehiculo e implementa la interfaz Motor. Define comportamientos específicos
 * como acelerar, frenar y calcular las revoluciones del motor.
 */

public class Terrestre extends Vehiculo implements Motor {

    public Terrestre(int velocidadActual, int velocidadMaxima) {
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

    @Override
    public void imprimir() {
        System.out.println("Tipo: Terrestre");
        super.imprimir();
    }
}


