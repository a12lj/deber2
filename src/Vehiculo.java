
/*
 * Author: Alysson Guaman
 * Fecha y Versión: 26/10/2025 Versión 1.0
 * Descripción: Esta clase abstracta denominada Vehiculo modela las características generales
 * de un vehículo. Contiene atributos y métodos comunes como la velocidad actual y máxima,
 * además de las operaciones para acelerar, frenar e imprimir información.
 */

public abstract class Vehiculo {
    protected int velocidadActual;
    protected int velocidadMaxima;

    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    /** Muestra estado actual del vehículo. */
    public void imprimir() {
        System.out.println("Velocidad actual: " + velocidadActual);
        System.out.println("Velocidad máxima: " + velocidadMaxima);
    }

    /** Contratos a implementar en las subclases. */
    public abstract void acelerar(int velocidad);
    public abstract void frenar(int velocidad);
}

