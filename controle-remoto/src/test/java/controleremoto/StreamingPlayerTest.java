package controleremoto;

import controleremoto.dispositivos.StreamingPlayer;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes - Streaming Player")
class StreamingPlayerTest {

    private StreamingPlayer player;

    @BeforeEach
    void setUp() {
        player = new StreamingPlayer();
    }

    @Test
    @DisplayName("Player inicia desligado e sem conteúdo")
    void deveIniciarDesligado() {
        assertFalse(player.isLigado());
        assertFalse(player.isReproduzindo());
        assertNull(player.getConteudoAtual());
    }

    @Test
    @DisplayName("Deve ligar o player")
    void deveLigar() {
        player.ligar();
        assertTrue(player.isLigado());
    }

    @Test
    @DisplayName("Deve desligar o player e limpar estado")
    void deveDesligar() {
        player.ligar();
        player.reproduzir("Inception");
        player.desligar();
        assertFalse(player.isLigado());
        assertFalse(player.isReproduzindo());
        assertNull(player.getConteudoAtual());
    }

    @Test
    @DisplayName("Deve reproduzir um conteúdo quando ligado")
    void deveReproduzirConteudo() {
        player.ligar();
        player.reproduzir("Interestelar");
        assertTrue(player.isReproduzindo());
        assertEquals("Interestelar", player.getConteudoAtual());
    }

    @Test
    @DisplayName("Deve pausar a reprodução")
    void devePausarReproducao() {
        player.ligar();
        player.reproduzir("Matrix");
        player.pausar();
        assertFalse(player.isReproduzindo());
        assertEquals("Matrix", player.getConteudoAtual());
    }

    @Test
    @DisplayName("Deve parar a reprodução e limpar conteúdo")
    void deveParar() {
        player.ligar();
        player.reproduzir("Oppenheimer");
        player.parar();
        assertFalse(player.isReproduzindo());
        assertNull(player.getConteudoAtual());
    }

    @Test
    @DisplayName("Deve lançar exceção ao reproduzir com player desligado")
    void deveLancarExcecaoReproduziDesligado() {
        assertThrows(IllegalStateException.class, () -> player.reproduzir("Duna"));
    }

    @Test
    @DisplayName("Deve lançar exceção ao reproduzir conteúdo nulo")
    void deveLancarExcecaoConteudoNulo() {
        player.ligar();
        assertThrows(IllegalArgumentException.class, () -> player.reproduzir(null));
    }

    @Test
    @DisplayName("Deve lançar exceção ao reproduzir conteúdo vazio")
    void deveLancarExcecaoConteudoVazio() {
        player.ligar();
        assertThrows(IllegalArgumentException.class, () -> player.reproduzir("   "));
    }

    @Test
    @DisplayName("Deve lançar exceção ao pausar com player desligado")
    void deveLancarExcecaoPausarDesligado() {
        assertThrows(IllegalStateException.class, () -> player.pausar());
    }

    @Test
    @DisplayName("Deve lançar exceção ao parar com player desligado")
    void deveLancarExcecaoParaDesligado() {
        assertThrows(IllegalStateException.class, () -> player.parar());
    }
}
