package project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ThreadAtletaTest {

    @Test
    void testExecucaoThread() throws InterruptedException {
        int numVoltas = 2;
        Corrida corrida = new Corrida(numVoltas);
        Atleta atleta = new Atleta(1, "Test Runner");
        corrida.adicionarAtleta(atleta);

        ThreadAtleta threadAtleta = new ThreadAtleta(atleta, corrida, 0.01, 0.02);
        Thread t = new Thread(threadAtleta);
        
        t.start();
        t.join(2000);

        assertFalse(t.isAlive(), "A thread deveria ter terminado");
        assertEquals(numVoltas, atleta.getTemposVoltas().size(), "Deveria ter completado todas as voltas");
        assertTrue(atleta.getTempoTotal() > 0, "Tempo total deve ser maior que zero");
    }
}
