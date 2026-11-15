
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */

public abstract class Entorno implements Armas{
    protected String nombre;
    protected String descripcion; //(Solo que describa elementos especiales)
    protected int id; //identificador para los tipos de luchadores (Peru: 1, Mexico: 2, Ecuador: 3, Estados Unidos: 4)
    protected boolean armas;
    protected int danioEntorno;
    protected int danioArmas;

    public Entorno(String nombre, String descripcion, int id, int danioEntorno, boolean armas) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.danioEntorno = danioEntorno;
        this.id = id;
        this.armas = armas;
    }

    public void setArmas(boolean armas) {
        this.armas = armas;
    }
    
    public boolean getArmas() {
        return armas;
    } //Para obtener y verificar si tiene armas el entorno

    public int getId() {
        return id;
    } //Obtener el identificador del entorno
    
    public abstract void Descripcion(); // Aplicar polimorfismo para mostrar la descripcion del escenario

    public int getDanioEntorno() {
        return danioEntorno;
    }
    
    public int getDanioArmas(){
        return danioArmas;
    }
    
    @Override
    public abstract void textoArma(Personaje p);
    
}
