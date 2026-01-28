package project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class AtletaTest {

    @Test
    void testRegistrarVolta() {
        Atleta atleta = new Atleta(1, "Atleta Teste");
        atleta.registrarVolta(10.5);
        atleta.registrarVolta(12.0);

        assertEquals(22.5, atleta.getTempoTotal(), 0.001, "O tempo total deve ser a soma das voltas");
        assertEquals(2, atleta.getTemposVoltas().size(), "O número de voltas registradas deve ser 2");
        
        List<Double> voltas = atleta.getTemposVoltas();
        assertEquals(10.5, voltas.get(0), 0.001, "A primeira volta deve ser 10.5");
        assertEquals(12.0, voltas.get(1), 0.001, "A segunda volta deve ser 12.0");
    }

    @Test
    void testGetIdAndNome() {
        Atleta atleta = new Atleta(5, "Bolt");
        assertEquals(5, atleta.getId(), "O ID do atleta deve ser 5");
        assertEquals("Bolt", atleta.getNome(), "O nome do atleta deve ser Bolt");
    }
    
    @Test
    void testTempoTotalInicial() {
        Atleta atleta = new Atleta(1, "Novo");
        assertEquals(0.0, atleta.getTempoTotal(), 0.001, "O tempo total inicial deve ser 0.0");
        assertTrue(atleta.getTemposVoltas().isEmpty(), "A lista de voltas deve estar vazia inicialmente");
    }
}
