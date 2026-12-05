package chronoconflux.app;

import chronoconflux.model.board.Coordenada;
import chronoconflux.model.board.Tablero;
import chronoconflux.model.board.TipoTerreno;

public class Main {

    public static void main(String[] args) {
        System.out.println("ChronoConflux iniciado correctamente");

        Tablero tablero = new Tablero(5, 8);

        tablero.cambiarTerreno(new Coordenada(1, 2), TipoTerreno.OBSTACULO);

        tablero.cambiarTerreno(new Coordenada(2, 4), TipoTerreno.PELIGRO);

        tablero.cambiarTerreno(new Coordenada(4, 7), TipoTerreno.OBJETIVO);

        tablero.imprimir();
    }
}