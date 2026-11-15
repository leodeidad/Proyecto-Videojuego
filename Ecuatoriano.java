
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class Ecuatoriano extends Personaje {

    public Ecuatoriano(String nombre) {
        super(130, 40, 20, 4, 65, 2);
        this.nombre = nombre;
    }

    @Override
    public void datos() {
        System.out.println("Y aparece desde las lomas de Quito el luchador con la mejor gastronomia el "
                + nombre + " con su amigable condor de compania. \nLlega con:\nVida: "
                + vida + "\nFuerza: " + fuerza + "\nDefensa: " + defensa + "\nEspecial: " + especial
                + "\nEnergia: " + energia + "\n");
    }

    //Implementación Interfaces de texto heredadas del abstract Personajes
    @Override
    public void textoAtaque() {
        System.out.println(getNombre() + " ataca en conjunto con sus condor.");
    }

    @Override
    public void textoAtaqueEspecial() {
        System.out.println(getNombre() + " absorve energia del Inti y carga "
                + "para atacar con todas sus fuerzas.");
    }

    @Override
    public void textoDefensa() {
        System.out.println(getNombre() + " llama a la PachaMama y se cubre con tierra.");
    }
}
