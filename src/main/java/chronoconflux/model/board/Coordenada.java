package chronoconflux.model.board;

public class Coordenada {
    private final int fila;
    private final int columna;

    public Coordenada(int fila, int columna){
        if (fila < 0 || columna < 0){
            throw new IllegalArgumentException("La fila y la columna no puede ser negativas.");
        }
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna(){
        return columna;
    }

    @Override
    public String toString() {
        return "(" + fila + ", " + columna + ")";
    }
}
