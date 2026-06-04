package controlador;
import java.util.Scanner;
import modelo.Tablero;
import modelo.Casilla;
import vista.VistaConsola;
public class Juego {
    private Tablero tablero;
    private VistaConsola vista;
    private Scanner sc;
    public Juego() {
        tablero = new Tablero();
        vista = new VistaConsola();
        sc = new Scanner(System.in);
    }
    public void iniciar() {
        boolean jugando = true;
        while (jugando) {
            vista.mostrarTablero(tablero.getTablero());
            System.out.print("Ingresa coordenada (ej: A5): ");
            String input = sc.nextLine().toUpperCase();
            boolean marcar = false;
            // Detectar si quiere marcar
            if (input.startsWith("M")) {
                marcar = true;
                input = input.substring(2);
            }
            // convertir coordenadas
            int fila = input.charAt(0) - 'A';
            int col = Integer.parseInt(input.substring(1)) - 1;
            Casilla c = tablero.getTablero()[fila][col];
            if (marcar) {
            // 🚩 marcar o desmarcar
            c.setMarcada(!c.isMarcada());
            } else {
                if (c.isMina()) {
                    System.out.println("¡BOOM! Perdiste");
                    c.setDescubierta(true);
                    vista.mostrarTablero(tablero.getTablero());
                    jugando = false;
                } else {
                    tablero.descubrirCasilla(fila, col);
                    if (tablero.verificarVictoria()) {
                        vista.mostrarTablero(tablero.getTablero());
                        System.out.println("¡FELICIDADES GANASTE!");
                        jugando = false;
                    }
                }
            }
        }
    }
}
      
