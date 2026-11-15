
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */
public class AplicarDanioArmas implements DanioArmas {

    @Override
    public int danioArmas(Personaje p1, Personaje p2, Entorno entorno) {
        if (entorno.getArmas()) {
            int vidaRestante = 0;
            vidaRestante = p2.getVida() - 40;
            entorno.setArmas(false);
            return vidaRestante;
        } else {
            int vidaRestante = 0;
            vidaRestante = p2.getVida() - p1.getFuerza();
            return vidaRestante;
        }
    }
}
