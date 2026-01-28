package project;

import java.util.Random;

public class ThreadAtleta implements Runnable {
    private final Atleta atleta;
    private final Corrida corrida;
    private final double minTempo;
    private final double maxTempo;
    private final Random random;

    public ThreadAtleta(Atleta atleta, Corrida corrida, double minTempo, double maxTempo) {
        this.atleta = atleta;
        this.corrida = corrida;
        this.minTempo = minTempo;
        this.maxTempo = maxTempo;
        this.random = new Random();
    }

    @Override
    public void run() {
        for (int i = 1; i <= corrida.getNumVoltas(); i++) {
            double tempoVolta = minTempo + (maxTempo - minTempo) * random.nextDouble();

            // Simula o tempo da volta (opcional, para visualização em tempo real)
            try {
                Thread.sleep((long) (tempoVolta * 100)); // Escala reduzida para não demorar muito
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            atleta.registrarVolta(tempoVolta);
            corrida.registrarResultado();
        }
    }
}
