
/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */

public class AplicarDanioEntorno implements DanioEntorno {

    @Override
    public void danioEntorno(Personaje p1, Personaje p2, Entorno entorno) {
        Personaje a;
        for (int i = 0; i <= 1; i++) {
            if (i == 0) {
                a = p1;
            } else {
                a = p2;
            }
            if (a.getId() != entorno.getId()) {
                a.setVida(a.getVida() - entorno.getDanioEntorno());
                System.out.println(a.getNombre() + " recibio danio del entorno.");
            }
        }
    }
}
