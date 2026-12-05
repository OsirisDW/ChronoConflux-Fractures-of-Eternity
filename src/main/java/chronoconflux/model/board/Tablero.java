package chronoconflux.model.board;

public class Tablero {
    
    private final int cantidadFilas;
    private final int cantidadColumnas;
    private final Casilla[][] casillas;

    public Tablero(int cantidadFilas, int cantidadColumnas) {
        if (cantidadFilas <=0 || cantidadColumnas <=0) {
            throw new IllegalArgumentException("EL tablero debe tener al menos una fila y una columna.");
        }

        this.cantidadFilas = cantidadFilas;
        this.cantidadColumnas = cantidadColumnas;
        this.casillas = new Casilla[cantidadFilas][cantidadColumnas];

        inicializarCasillas();
    }

    private void inicializarCasillas() {
        for (int fila = 0; fila < cantidadFilas; fila++) {
            for (int columna = 0; columna < cantidadColumnas; columna++) {
                Coordenada coordenada = new Coordenada(fila, columna);

                casillas[fila][columna] = new Casilla(coordenada, TipoTerreno.NORMAL);
            }
        }
    }

    public int getCantidadFilas() {
        return cantidadFilas;
    }

    public int getCantidadColumnas(){
        return cantidadColumnas;
    }

    public boolean contieneCoordenada(Coordenada coordenada) {
        if (coordenada == null) {
            return false;
        }

        return coordenada.getFila() >= 0 && coordenada.getFila() < cantidadFilas && coordenada.getColumna() >= 0 && coordenada.getColumna() < cantidadColumnas;
    }

    public Casilla obtenerCasilla(Coordenada coordenada) {
        if (!contieneCoordenada(coordenada)) {
            throw new IllegalArgumentException("La coordenada está fuera del tablero: " + coordenada);
        }

        return casillas[
            coordenada.getFila()
        ][
            coordenada.getColumna()
        ];
    }

    public void cambiarTerreno(Coordenada coordenada, TipoTerreno nuevoTerreno){
        Casilla casilla = obtenerCasilla(coordenada);
        casilla.setTipoTerreno(nuevoTerreno);
    }

    public void imprimir() {
        System.out.println();

        for (int fila = 0; fila < cantidadFilas; fila++) {
            for (int columna = 0; columna < cantidadColumnas; columna++) {

                System.out.print(casillas[fila][columna].obtenerSimbolo() + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
