package controleremoto;

import controleremoto.dispositivos.SomSurround;
import controleremoto.dispositivos.StreamingPlayer;
import controleremoto.dispositivos.Televisao;
import controleremoto.facade.ControleRemotoFacade;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes - Controle Remoto Façade")
class ControleRemotoFacadeTest {

    private Televisao televisao;
    private SomSurround somSurround;
    private StreamingPlayer streamingPlayer;
    private ControleRemotoFacade controle;

    @BeforeEach
    void setUp() {
        televisao = new Televisao();
        somSurround = new SomSurround();
        streamingPlayer = new StreamingPlayer();
        controle = new ControleRemotoFacade(televisao, somSurround, streamingPlayer);
    }
    
    @Test
    @DisplayName("Modo Cinema deve ligar todos os dispositivos")
    void modoCinemaDeveLigarTodosOsDispositivos() {
        controle.ativarModoCinema("Avatar 2");

        assertTrue(televisao.isLigada());
        assertTrue(somSurround.isLigado());
        assertTrue(streamingPlayer.isLigado());
    }

    @Test
    @DisplayName("Modo Cinema deve reproduzir o filme informado")
    void modoCinemaDeveReproduzirFilme() {
        controle.ativarModoCinema("Duna: Parte 2");

        assertTrue(streamingPlayer.isReproduzindo());
        assertEquals("Duna: Parte 2", streamingPlayer.getConteudoAtual());
    }

    @Test
    @DisplayName("Modo Cinema deve configurar som em SURROUND 5.1")
    void modoCinemaDeveConfigurarSomSurround() {
        controle.ativarModoCinema("Barbie");

        assertEquals("SURROUND 5.1", somSurround.getModo());
    }
    
    @Test
    @DisplayName("Desligar tudo deve desligar todos os dispositivos")
    void desligarTudoDeveDesligarTodos() {
        controle.ativarModoCinema("The Batman");
        controle.desligarTudo();

        assertFalse(televisao.isLigada());
        assertFalse(somSurround.isLigado());
        assertFalse(streamingPlayer.isLigado());
    }

    @Test
    @DisplayName("Desligar tudo deve parar a reprodução")
    void desligarTudoDeveParaReproducao() {
        controle.ativarModoCinema("Blade Runner 2049");
        controle.desligarTudo();

        assertFalse(streamingPlayer.isReproduzindo());
        assertNull(streamingPlayer.getConteudoAtual());
    }
    
    @Test
    @DisplayName("Modo TV deve ligar TV e som")
    void modoTVDeveLigarTVeSom() {
        controle.ativarModoTV(13);

        assertTrue(televisao.isLigada());
        assertTrue(somSurround.isLigado());
    }

    @Test
    @DisplayName("Modo TV deve ir para o canal informado")
    void modoTVDeveIrParaCanal() {
        controle.ativarModoTV(7);

        assertEquals(7, televisao.getCanal());
    }

    @Test
    @DisplayName("Modo TV deve definir som em STEREO")
    void modoTVDeveDefinirSomStereo() {
        controle.ativarModoTV(1);

        assertEquals("STEREO", somSurround.getModo());
    }
    
    @Test
    @DisplayName("Pausar entretenimento deve pausar streaming")
    void pausarEntretenimentoDevePausarStreaming() {
        controle.ativarModoCinema("Gladiador 2");
        controle.pausarEntretenimento();

        assertFalse(streamingPlayer.isReproduzindo());
        assertEquals("Gladiador 2", streamingPlayer.getConteudoAtual());
    }
    
    @Test
    @DisplayName("Deve aumentar volume via facade")
    void deveAumentarVolume() {
        controle.ativarModoCinema("Tenet");
        int volumeAntes = somSurround.getVolume();
        controle.aumentarVolume();

        assertEquals(volumeAntes + 1, somSurround.getVolume());
    }

    @Test
    @DisplayName("Deve diminuir volume via facade")
    void deveDiminuirVolume() {
        controle.ativarModoCinema("Tenet");
        int volumeAntes = somSurround.getVolume();
        controle.diminuirVolume();

        assertEquals(volumeAntes - 1, somSurround.getVolume());
    }

    @Test
    @DisplayName("Deve mudar canal via facade")
    void deveMudarCanal() {
        controle.ativarModoTV(1);
        controle.mudarCanal(20);

        assertEquals(20, televisao.getCanal());
    }

    @Test
    @DisplayName("Deve avançar próximo canal via facade")
    void deveAvancarProximoCanal() {
        controle.ativarModoTV(5);
        controle.proximoCanal();

        assertEquals(6, televisao.getCanal());
    }

    @Test
    @DisplayName("Deve voltar canal anterior via facade")
    void deveVoltarCanalAnterior() {
        controle.ativarModoTV(5);
        controle.canalAnterior();

        assertEquals(4, televisao.getCanal());
    }

    @Test
    @DisplayName("Deve reproduzir conteúdo via facade")
    void deveReproduzirConteudo() {
        controle.ativarModoCinema("Inception");
        controle.reproduzir("Interestelar");

        assertEquals("Interestelar", streamingPlayer.getConteudoAtual());
        assertTrue(streamingPlayer.isReproduzindo());
    }

    @Test
    @DisplayName("Deve executar fluxo completo: cinema → pausa → retoma → desliga")
    void deveExecutarFluxoCompleto() {
        controle.ativarModoCinema("2001: Uma Odisseia no Espaço");
        assertTrue(streamingPlayer.isReproduzindo());

        controle.pausarEntretenimento();
        assertFalse(streamingPlayer.isReproduzindo());

        controle.reproduzir("2001: Uma Odisseia no Espaço");
        assertTrue(streamingPlayer.isReproduzindo());

        controle.desligarTudo();
        assertFalse(televisao.isLigada());
        assertFalse(somSurround.isLigado());
        assertFalse(streamingPlayer.isLigado());
    }
}
