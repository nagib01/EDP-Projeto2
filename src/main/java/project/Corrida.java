package project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Corrida {
    private final List<Atleta> atletas;
    private final int numVoltas;

    public Corrida(int numVoltas) {
        this.numVoltas = numVoltas;
        this.atletas = Collections.synchronizedList(new ArrayList<>());
    }

    public void adicionarAtleta(Atleta a) {
        atletas.add(a);
    }

    public synchronized void registrarResultado() {
        exibirRanking();
    }

    // Removido 'synchronized' da assinatura para evitar bloquear o objeto 'Corrida' inteiro
   
    public void exibirRanking() {
        List<Atleta> ranking;
        // Bloco sincronizado garante atomicidade na cópia da lista (Snapshot)
        synchronized (atletas) {
            ranking = new ArrayList<>(atletas);
        }
        ranking.sort(Comparator.comparingDouble(Atleta::getTempoTotal));

        System.out.println("\n--- Ranking Atual ---");
        for (int i = 0; i < ranking.size(); i++) {
            Atleta a = ranking.get(i);
            int voltas = a.getTemposVoltas().size();
            double media = voltas > 0 ? a.getTempoTotal() / voltas : 0.0;
            System.out.printf("%d. %s - Voltas: %d/%d - Tempo Total: %.2f s - Média: %.2f s%n", 
                (i + 1), a.getNome(), voltas, numVoltas, a.getTempoTotal(), media);
        }
    }

    public int getNumVoltas() {
        return numVoltas;
    }
}
