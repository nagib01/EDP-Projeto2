package project;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CorridaTest {

    @Test
    void testAdicionarAtleta() {
        Corrida corrida = new Corrida(5);
        Atleta a1 = new Atleta(1, "A1");
        
        assertDoesNotThrow(() -> corrida.adicionarAtleta(a1), "Não deve lançar exceção ao adicionar atleta");
    }

    @Test
    void testGetNumVoltas() {
        Corrida corrida = new Corrida(10);
        assertEquals(10, corrida.getNumVoltas(), "O número de voltas deve ser 10");
    }
    
    @Test
    void testExibirRankingSemErro() {
        Corrida corrida = new Corrida(3);
        Atleta a1 = new Atleta(1, "A1");
        a1.registrarVolta(10.0);
        corrida.adicionarAtleta(a1);
        
        assertDoesNotThrow(corrida::exibirRanking, "Exibir ranking não deve lançar exceção");
    }
}
