
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class Peru extends Entorno {

    //Peru  Esta orientada a Personajes peruanos
    public Peru() {
        super("Peru", "En un lugar desertico  y lleno de polvo...", 1, 5, true);
    }

    @Override
    public void Descripcion() {
        System.out.print(this.descripcion + "\n");
    }
    
    @Override
    public void textoArma(Personaje p1) {
        System.out.println(p1.getNombre() + " lanza arena en los ojos del contricante y asesta un golpe fulminante.");
    }
}
