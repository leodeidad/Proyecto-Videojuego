
import java.util.Random;

/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026 
 *         Profesor: Pablo Saa Taller 03: Tunning Videojuego
 */
public class Combate {

    Random random = new Random();
    int rand;
    Personaje personaje1;
    Personaje personaje2;
    Entorno escenario;
    AplicarDanioTotal vidaRestante = new AplicarDanioTotal();
    DanioEntorno e = new AplicarDanioEntorno();
    AplicarDanioArmas d = new AplicarDanioArmas();

    public Combate(Personaje personaje1, Personaje personaje2, Entorno escenario) {
        this.personaje1 = personaje1;
        this.personaje2 = personaje2;
        this.escenario = escenario;
    }

    public void newCombate() {
        Personaje a, b;
        escenario.Descripcion();
        personaje1.datos();
        personaje2.datos();
        System.out.println("1, 2, 3 que empieze la Lucha!");
        //Selecciona de forma aleatoria el turno de los personajes
        do {
            //Se genera un numero aleatorio entre 0 y 1
            //Se utilizan las variables a y b para asignar al jugador 1 y 2
            //segun si salio 1 y 0
            if (random.nextInt(2) == 0) {
                a = this.personaje1;
                b = this.personaje2;
            } else {
                a = this.personaje2;
                b = this.personaje1;
            }
            //Se genera otro numero aleatorio entre 0 y 3 
            //Segun el numero el jugador asignado como a o b en la instancia anterior
            //realiza uno de las tres acciones
            rand = random.nextInt(3);
            switch (rand) {
                case 0:
                    a.textoAtaque();
                    int v1 = vidaRestante.aplicarDanioTotal(a, b, new DanioAtaqueNormal());
                    b.setVida(v1);
                    e.danioEntorno(a, b, escenario);
                    System.out.println("Vida de " + a.getNombre() + ": " + a.getVida());
                    System.out.println("Vida de " + b.getNombre() + ": " + b.getVida());
                    break;
                case 1:
                    a.textoAtaqueEspecial();
                    int v2 = vidaRestante.aplicarDanioTotal(a, b, new DanioAtaqueEspecial());
                    b.setVida(v2);
                    e.danioEntorno(a, b, escenario);
                    System.out.println("Vida de " + a.getNombre() + ": " + a.getVida());
                    System.out.println("Vida de " + b.getNombre() + ": " + b.getVida());
                    break;
                case 2:
                    if(escenario.getArmas()){
                        escenario.textoArma(a);
                    }
                    int v3 = d.danioArmas(a, b, escenario);
                    b.setVida(v3);
                    e.danioEntorno(a, b, escenario);
                    System.out.println("Vida de " + a.getNombre() + ": " + a.getVida());
                    System.out.println("Vida de " + b.getNombre() + ": " + b.getVida());
                    break;
            }
        } while (a.isVivo() && b.isVivo());
        if (a.isVivo()) {
            System.out.println("Y despues de una ardua pelea " + a.getNombre() + " logra vencer y llevarse la gloria.");
        } else if (b.isVivo()) {
            System.out.println("Y despues de una ardua pelea " + b.getNombre() + " logra vencer y llevarse la gloria.");
        } else {
            System.out.println("Ambos luchadores caen al mismo tiempo. ¡Es un empate!");
        }
    }
}
