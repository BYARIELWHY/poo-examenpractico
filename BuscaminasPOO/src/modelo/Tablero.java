package modelo;
import java.util.Random;
public class Tablero {
    private Casilla[][] tablero;
    private int tamaño = 10;
    private int minas = 10;
    public Tablero() {
        tablero = new Casilla[tamaño][tamaño];
        // Crear casillas vacias
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño; j++) {
                tablero[i][j] = new Casilla();
            }
        }
        ponerMinas();
        ponerNumeros();
    }
    // Poner minas aleatorias
    private void ponerMinas() {
        Random r = new Random();
        int contador = 0;
        while (contador < minas) {
            int f = r.nextInt(tamaño);
            int c = r.nextInt(tamaño);
            if (!tablero[f][c].isMina()) {
                tablero[f][c].setMina(true);
                contador++;
            }
        }
    }
    // Calcular numeros alrededor
    private void ponerNumeros() {
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño; j++) {
                if (!tablero[i][j].isMina()) {
                    int minasCerca = 0;
                    for (int x = i - 1; x <= i + 1; x++) {
                        for (int y = j - 1; y <= j + 1; y++) {
                            if (x >= 0 && x < tamaño && y >= 0 && y < tamaño) {
                                if (tablero[x][y].isMina()) {
                                    minasCerca++;
                                }
                            }
                        }
                    }
                    tablero[i][j].setMinasAlrededor(minasCerca);
                }
            }
        }
    }
    // Descubrir en cadena
       public void descubrirCasilla(int fila, int col) {
    // Evitar errores de limites
       if (fila < 0 || fila >= tamaño || col < 0 || col >= tamaño) {
       return;
       }
       Casilla c = tablero[fila][col];
    // si ya está abierta, no hacer nada      
       if (c.isDescubierta()) {
            return;
        }
    // descubrir
        c.setDescubierta(true);
    // si es 0, abrir alrededor automaticamente
       if (c.getMinasAlrededor() == 0 && !c.isMina()) {
            for (int i = fila - 1; i <= fila + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    descubrirCasilla(i, j); // recursivo
                }
            }
        }
    }
    public Casilla[][] getTablero() {
        return tablero;
    }
    public boolean verificarVictoria() {
    for (int i = 0; i < tamaño; i++) {
        for (int j = 0; j < tamaño; j++) {
            Casilla c = tablero[i][j];           
            if (!c.isMina() && !c.isDescubierta()) {
                return false;
            }
        }
    }
    return true; // ganaste 
  }
}