package controleremoto;

import controleremoto.dispositivos.SomSurround;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes - Som Surround")
class SomSurroundTest {

    private SomSurround som;

    @BeforeEach
    void setUp() {
        som = new SomSurround();
    }

    @Test
    @DisplayName("Som inicia desligado com volume 15 e modo STEREO")
    void deveIniciarComEstadoPadrao() {
        assertFalse(som.isLigado());
        assertEquals(15, som.getVolume());
        assertEquals("STEREO", som.getModo());
    }

    @Test
    @DisplayName("Deve ligar o sistema de som")
    void deveLigar() {
        som.ligar();
        assertTrue(som.isLigado());
    }

    @Test
    @DisplayName("Deve desligar o sistema de som")
    void deveDesligar() {
        som.ligar();
        som.desligar();
        assertFalse(som.isLigado());
    }

    @Test
    @DisplayName("Deve aumentar volume quando ligado")
    void deveAumentarVolume() {
        som.ligar();
        int inicial = som.getVolume();
        som.aumentarVolume();
        assertEquals(inicial + 1, som.getVolume());
    }

    @Test
    @DisplayName("Deve diminuir volume quando ligado")
    void deveDiminuirVolume() {
        som.ligar();
        int inicial = som.getVolume();
        som.diminuirVolume();
        assertEquals(inicial - 1, som.getVolume());
    }

    @Test
    @DisplayName("Deve lançar exceção ao aumentar volume desligado")
    void deveLancarExcecaoVolumeDesligado() {
        assertThrows(IllegalStateException.class, () -> som.aumentarVolume());
    }

    @Test
    @DisplayName("Deve definir modo de áudio corretamente")
    void deveDefinirModo() {
        som.ligar();
        som.definirModo("SURROUND 5.1");
        assertEquals("SURROUND 5.1", som.getModo());
    }

    @Test
    @DisplayName("Deve converter modo para maiúsculas")
    void deveConverterModoParaMaiusculas() {
        som.ligar();
        som.definirModo("dolby atmos");
        assertEquals("DOLBY ATMOS", som.getModo());
    }

    @Test
    @DisplayName("Deve lançar exceção ao definir modo vazio")
    void deveLancarExcecaoModoVazio() {
        som.ligar();
        assertThrows(IllegalArgumentException.class, () -> som.definirModo(""));
    }

    @Test
    @DisplayName("Deve lançar exceção ao definir modo nulo")
    void deveLancarExcecaoModoNulo() {
        som.ligar();
        assertThrows(IllegalArgumentException.class, () -> som.definirModo(null));
    }

    @Test
    @DisplayName("Deve lançar exceção ao definir modo com som desligado")
    void deveLancarExcecaoModoDesligado() {
        assertThrows(IllegalStateException.class, () -> som.definirModo("STEREO"));
    }

    @Test
    @DisplayName("Não deve ultrapassar volume máximo")
    void naoDeveUltrapassarVolumeMaximo() {
        som.ligar();
        for (int i = 0; i <= 100; i++) som.aumentarVolume();
        assertEquals(100, som.getVolume());
    }
}
