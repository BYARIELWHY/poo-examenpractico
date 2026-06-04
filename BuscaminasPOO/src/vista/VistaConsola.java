package vista;
import modelo.Casilla;
public class VistaConsola {
    public void mostrarTablero(Casilla[][] tablero) {
        int tamaño = tablero.length;
        // Mostrar numeros arriba
        System.out.print("   ");
        for (int i = 1; i <= tamaño; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        // Mostrar filas con letras
        for (int i = 0; i < tamaño; i++) {
            char letra = (char) ('A' + i);
            System.out.print(letra + "  ");
            for (int j = 0; j < tamaño; j++) {
                Casilla c = tablero[i][j];
                if (!c.isDescubierta()) {
                	if (c.isMarcada()) {
                        System.out.print("F "); // 🚩 bandera
                    } else {
                        System.out.print("# "); // tapado
                    }
                } else if (c.isMina()) {
                    System.out.print("X "); // mina 
                } else {
                    System.out.print(c.getMinasAlrededor() + " ");
                }
            }
            System.out.println();
        }
    }
}    