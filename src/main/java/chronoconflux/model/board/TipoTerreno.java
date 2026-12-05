package chronoconflux.model.board;

public enum TipoTerreno {
    
    NORMAL('.'),
    OBSTACULO('#'),
    PELIGRO('!'),
    OBJETIVO('O');

    private final char simbolo;

    TipoTerreno(char simbolo) {
        this.simbolo = simbolo;
    }

    public char getSimbolo() {
        return simbolo;
    }
}
