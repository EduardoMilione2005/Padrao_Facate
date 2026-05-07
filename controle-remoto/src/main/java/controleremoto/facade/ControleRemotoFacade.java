package controleremoto.facade;

import controleremoto.dispositivos.Televisao;
import controleremoto.dispositivos.SomSurround;
import controleremoto.dispositivos.StreamingPlayer;

public class ControleRemotoFacade {

    private final Televisao televisao;
    private final SomSurround somSurround;
    private final StreamingPlayer streamingPlayer;

    public ControleRemotoFacade(Televisao televisao,
                                SomSurround somSurround,
                                StreamingPlayer streamingPlayer) {
        this.televisao = televisao;
        this.somSurround = somSurround;
        this.streamingPlayer = streamingPlayer;
    }
    
    public void ativarModoCinema(String filme) {
        System.out.println("\n=== Ativando Modo Cinema ===");
        televisao.ligar();
        somSurround.ligar();
        somSurround.definirModo("SURROUND 5.1");
        streamingPlayer.ligar();
        streamingPlayer.reproduzir(filme);
        System.out.println("=== Modo Cinema ativado! ===\n");
    }
    
    public void desligarTudo() {
        System.out.println("\n=== Desligando tudo ===");
        streamingPlayer.parar();
        streamingPlayer.desligar();
        somSurround.desligar();
        televisao.desligar();
        System.out.println("=== Todos os dispositivos desligados ===\n");
    }

    public void ativarModoTV(int canal) {
        System.out.println("\n=== Ativando Modo TV ===");
        televisao.ligar();
        somSurround.ligar();
        somSurround.definirModo("STEREO");
        televisao.mudarCanal(canal);
        System.out.println("=== Modo TV ativado! ===\n");
    }

    public void pausarEntretenimento() {
        System.out.println("\n=== Pausando ===");
        streamingPlayer.pausar();
        System.out.println("=== Entretenimento pausado ===\n");
    }
    
    public void aumentarVolume() {
        somSurround.aumentarVolume();
    }

    public void diminuirVolume() {
        somSurround.diminuirVolume();
    }

    public void mudarCanal(int canal) {
        televisao.mudarCanal(canal);
    }

    public void proximoCanal() {
        televisao.proximoCanal();
    }

    public void canalAnterior() {
        televisao.canalAnterior();
    }

    public void reproduzir(String conteudo) {
        streamingPlayer.reproduzir(conteudo);
    }
    
    public Televisao getTelevisao() { return televisao; }
    public SomSurround getSomSurround() { return somSurround; }
    public StreamingPlayer getStreamingPlayer() { return streamingPlayer; }
}
