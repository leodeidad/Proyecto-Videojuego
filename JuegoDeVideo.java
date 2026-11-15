
import java.util.*;

/**
 *
 * @author Nombres: Andres Jimenez, Dylan Loyo, Joaquin Molina, Leonel Herrera
 *         Fecha: 16/11/2026
 *         Profesor: Pablo Saa
 *         Taller 03: Tunning Videojuego
 */

public class JuegoDeVideo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Personaje player1 = null;
        Personaje player2 = null;
        Entorno entorno = null;

        System.out.println("Lucha Latina");
        System.out.println("1. Guerrero Paloma");
        System.out.println("2. Caballero Aguila");
        System.out.println("3. Luchador Cuy");
        System.out.println("4. Mr.Hawk");
        
        System.out.println("Player 1 seleccione su luchador: ");
        int opcion = scanner.nextInt();
        
        switch (opcion) {
            case 1:
                player1 = new Peruano("Guerrero Paloma");
                break;
            case 2:
                player1 = new Mexicano("Guerrero Aguila");
                break;
            case 3:
                player1 = new Ecuatoriano("Luchador Cuy");
                break;
            case 4:
                player1 = new Gringo("Mr.Hawk");
                break;
            default:
                player1 = new Peruano("Guerrero Paloma");
        }
        
        System.out.println("Player 2 seleccione su luchador: ");
        opcion = scanner.nextInt();
        
        switch (opcion) {
            case 1:
                player2 = new Peruano("Guerrero Paloma");
                break;
            case 2:
                player2 = new Mexicano("Caballero Aguila");
                break;
            case 3:
                player2 = new Ecuatoriano("Luchador Cuy");
                break;
            case 4:
                player2 = new Gringo("Mr.Hawk");
                break;
            default:
                player2 = new Peruano("Guerrero Paloma");
        }
        System.out.println("Seleccione el pais de la lucha: ");
        System.out.println("1. Perú");
        System.out.println("2. México");
        System.out.println("3. Ecuador");
        System.out.println("4. Estados Unidos");
        opcion = scanner.nextInt();
        
        switch (opcion) {
            case 1:
                entorno = new Peru();
                break;
            case 2:
                entorno = new Mexico();
                break;
            case 3:
                entorno = new Ecuador();
                break;
            case 4:
                entorno = new EstadosUnidos();
                break;
            default:
                entorno = new Peru();
        }
        Combate pelea = new Combate(player1, player2, entorno);
        pelea.newCombate();

        scanner.close();
    }
}
