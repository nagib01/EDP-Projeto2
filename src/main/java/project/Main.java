package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Configuração da Corrida");
        System.out.print("Número de atletas: ");
        int numAtletas = scanner.nextInt();

        System.out.print("Número de voltas por atleta: ");
        int numVoltas = scanner.nextInt();

        System.out.print("Tempo mínimo por volta (s): ");
        double minTempo = scanner.nextDouble();

        System.out.print("Tempo máximo por volta (s): ");
        double maxTempo = scanner.nextDouble();

        Corrida corrida = new Corrida(numVoltas);
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= numAtletas; i++) {
            String nome = "Atleta " + i;
            Atleta atleta = new Atleta(i, nome);
            corrida.adicionarAtleta(atleta);
            
            ThreadAtleta threadAtleta = new ThreadAtleta(atleta, corrida, minTempo, maxTempo);
            Thread thread = new Thread(threadAtleta);
            threads.add(thread);
        }

        System.out.println("\nIniciando a corrida...");
        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n--- Corrida Finalizada ---");
        corrida.exibirRanking();
        
        scanner.close();
    }
}
