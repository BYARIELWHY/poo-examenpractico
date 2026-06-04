package modelo;
public class Casilla {
    private boolean esMina;
    private boolean descubierta;
    private boolean marcada;
    private int minasAlrededor;
    public Casilla() {
        this.esMina = false;
        this.descubierta = false;
        this.marcada = false;
        this.minasAlrededor = 0;
    }
    // GETTERS Y SETTERS
    public boolean isMina() {
        return esMina;
    }
    public void setMina(boolean esMina) {
        this.esMina = esMina;
    }
    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        this.minasAlrededor = minasAlrededor;
    }
}