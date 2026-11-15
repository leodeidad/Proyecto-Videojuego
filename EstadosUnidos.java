

/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */

public class EstadosUnidos extends Entorno{
    Personaje p1;
    
    public EstadosUnidos() {
        super("Estados Unidos", "En lugar lleno de armas y libertad...", 4, 5, true);
    }
    
    @Override
    public void Descripcion() {
        System.out.print(this.descripcion + "\n");
    }

    @Override
    public void textoArma(Personaje p1) {
        System.out.println(p1.getNombre() + " toma una granada del piso y la lanza.");
    }
}
