
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class Gringo extends Personaje {

    public Gringo(String nombre) {
        super(150, 30, 15, 3, 65, 4);
        this.nombre = nombre;
    }

    @Override
    public void datos() {
        System.out.println("Y llega desde la tierra del progreso y el poder "
                + nombre + " a repartir libertad. \nLlega con:\nVida: "
                + vida + "\nFuerza: " + fuerza + "\nDefensa: " + defensa + "\nEspecial: " + especial
                + "\nEnergia: " + energia + "\n");
    }

    //Implementación Interfaces de texto heredadas del abstract Personajes
    @Override
    public void textoAtaque() {
        System.out.println(getNombre() + " dispara una rafaga con su pistola.");
    }

    @Override
    public void textoAtaqueEspecial() {
        System.out.println(getNombre() + " toma su control nuclear "
                + "y envia una bomba al enemigo.");
    }

    @Override
    public void textoDefensa() {
        System.out.println(getNombre() + " alza un muro y se cubre de los malvados latinos.");
    }
}
