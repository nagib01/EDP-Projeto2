package project;

import java.util.ArrayList;
import java.util.List;

public class Atleta {
    private final int id;
    private final String nome;
    private final List<Double> temposVoltas;
    private double tempoTotal;

    public Atleta(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.temposVoltas = new ArrayList<>();
        this.tempoTotal = 0.0;
    }

    public synchronized void registrarVolta(double tempo) {
        temposVoltas.add(tempo);
        tempoTotal += tempo;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public synchronized double getTempoTotal() {
        return tempoTotal;
    }

    public synchronized List<Double> getTemposVoltas() {
        return new ArrayList<>(temposVoltas);
    }
}
