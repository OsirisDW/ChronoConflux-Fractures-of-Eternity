package chronoconflux.model.board;

public class Casilla {
    
    private final Coordenada coordenada;
    private TipoTerreno tipoTerreno;

    public Casilla(Coordenada coordenada, TipoTerreno tipoTerreno) {
        if (coordenada == null) {
            throw new IllegalArgumentException("La coordenada de la casilla no puede ser nula.");
        }

        if (tipoTerreno == null){
            throw new IllegalArgumentException("El tipo de terreno no puede ser nulo.");
        }

        this.coordenada = coordenada;
        this.tipoTerreno = tipoTerreno;
    }
    
    public Coordenada getCoordenada() {
        return coordenada;
    }

    public TipoTerreno getTipoTerreno() {
        return tipoTerreno;
    }

    public void setTipoTerreno(TipoTerreno tipoTerreno) {
        if (tipoTerreno == null) {
            throw new IllegalArgumentException("El tipo de terreno no puede ser nulo.");
        }

        this.tipoTerreno = tipoTerreno;
    }

    public boolean esTransitable() {
        return tipoTerreno != TipoTerreno.OBSTACULO;
    }

    public char obtenerSimbolo() {
        return tipoTerreno.getSimbolo();
    }
}
