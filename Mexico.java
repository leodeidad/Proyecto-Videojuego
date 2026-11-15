

/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */

public class Mexico extends Entorno {

    public Mexico() {
        super("Mexico", "En la tierra del maiz y del picante..." , 2, 5, true);
    }

    @Override
    public void Descripcion() {
          System.out.print(this.descripcion + "\n");
    }
    
    @Override
    public void textoArma(Personaje p1) {
        System.out.println(p1.getNombre() + " toma un chile picante y lo lanza a los ojos del rival.");
    }
    
}
