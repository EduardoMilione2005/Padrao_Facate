package controleremoto;

import controleremoto.dispositivos.Televisao;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes - Televisão")
class TelevisaoTest {

    private Televisao tv;

    @BeforeEach
    void setUp() {
        tv = new Televisao();
    }

    @Test
    @DisplayName("TV inicia desligada com volume 10 e canal 1")
    void deveIniciarDesligadaComEstadoPadrao() {
        assertFalse(tv.isLigada());
        assertEquals(10, tv.getVolume());
        assertEquals(1, tv.getCanal());
    }

    @Test
    @DisplayName("Deve ligar a TV com sucesso")
    void deveLigarTV() {
        tv.ligar();
        assertTrue(tv.isLigada());
    }

    @Test
    @DisplayName("Deve desligar a TV com sucesso")
    void deveDesligarTV() {
        tv.ligar();
        tv.desligar();
        assertFalse(tv.isLigada());
    }

    @Test
    @DisplayName("Deve aumentar o volume quando TV ligada")
    void deveAumentarVolume() {
        tv.ligar();
        int volumeInicial = tv.getVolume();
        tv.aumentarVolume();
        assertEquals(volumeInicial + 1, tv.getVolume());
    }

    @Test
    @DisplayName("Deve diminuir o volume quando TV ligada")
    void deveDiminuirVolume() {
        tv.ligar();
        int volumeInicial = tv.getVolume();
        tv.diminuirVolume();
        assertEquals(volumeInicial - 1, tv.getVolume());
    }

    @Test
    @DisplayName("Não deve ultrapassar o volume máximo (100)")
    void naoDeveUltrapassarVolumeMaximo() {
        tv.ligar();
        for (int i = 0; i <= 100; i++) tv.aumentarVolume();
        assertEquals(100, tv.getVolume());
    }

    @Test
    @DisplayName("Não deve diminuir abaixo do volume mínimo (0)")
    void naoDeveDescerAbaixoVolumeMinimo() {
        tv.ligar();
        for (int i = 0; i <= 15; i++) tv.diminuirVolume();
        assertEquals(0, tv.getVolume());
    }

    @Test
    @DisplayName("Deve lançar exceção ao aumentar volume com TV desligada")
    void deveLancarExcecaoAoAumentarVolumeSemLigar() {
        assertThrows(IllegalStateException.class, () -> tv.aumentarVolume());
    }

    @Test
    @DisplayName("Deve mudar para o canal informado")
    void deveMudarCanal() {
        tv.ligar();
        tv.mudarCanal(5);
        assertEquals(5, tv.getCanal());
    }

    @Test
    @DisplayName("Deve avançar para o próximo canal")
    void deveAvancarProximoCanal() {
        tv.ligar();
        tv.mudarCanal(3);
        tv.proximoCanal();
        assertEquals(4, tv.getCanal());
    }

    @Test
    @DisplayName("Deve voltar para o canal anterior")
    void deveVoltarCanalAnterior() {
        tv.ligar();
        tv.mudarCanal(5);
        tv.canalAnterior();
        assertEquals(4, tv.getCanal());
    }

    @Test
    @DisplayName("Deve lançar exceção ao informar canal inválido")
    void deveLancarExcecaoCanalInvalido() {
        tv.ligar();
        assertThrows(IllegalArgumentException.class, () -> tv.mudarCanal(0));
    }

    @Test
    @DisplayName("Deve lançar exceção ao mudar canal com TV desligada")
    void deveLancarExcecaoMudarCanalDesligada() {
        assertThrows(IllegalStateException.class, () -> tv.mudarCanal(5));
    }
}
