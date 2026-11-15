
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class Ecuador extends Entorno {
    Personaje p1;
    
    public Ecuador() {
        super("Ecuador", "En la tierra donde solo los arrechos sobreviven...", 3, 5, true);
    }

    @Override
    public void Descripcion() {
        System.out.print(this.descripcion + "\n");
    }
    
    @Override
    public void textoArma(Personaje p1) {
        System.out.println(p1.getNombre() + " toma una hortiga y provoca un ardor intenso en el contrincante.");
    }

}
