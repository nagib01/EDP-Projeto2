package project;

public class Resultado {
    private final int atletaId;
    private final String nomeAtleta;
    private final int numeroVolta;
    private final double tempoVolta;

    public Resultado(int atletaId, String nomeAtleta, int numeroVolta, double tempoVolta) {
        this.atletaId = atletaId;
        this.nomeAtleta = nomeAtleta;
        this.numeroVolta = numeroVolta;
        this.tempoVolta = tempoVolta;
    }

    public int getAtletaId() {
        return atletaId;
    }

    public String getNomeAtleta() {
        return nomeAtleta;
    }

    public int getNumeroVolta() {
        return numeroVolta;
    }

    public double getTempoVolta() {
        return tempoVolta;
    }
}
