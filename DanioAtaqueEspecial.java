/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class DanioAtaqueEspecial implements Danio{
    @Override
    public int aplicarDanio(Personaje p1, Personaje p2){
        int vidaRestante = 0;
        vidaRestante = p2.getVida() - p1.getEspecial();
        
        return vidaRestante;
    }
}
