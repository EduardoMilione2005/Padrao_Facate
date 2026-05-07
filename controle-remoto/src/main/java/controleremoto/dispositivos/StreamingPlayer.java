package controleremoto.dispositivos;

public class StreamingPlayer {
    private boolean ligado;
    private boolean reproduzindo;
    private String conteudoAtual;

    public StreamingPlayer() {
        this.ligado = false;
        this.reproduzindo = false;
        this.conteudoAtual = null;
    }

    public void ligar() {
        if (!ligado) {
            this.ligado = true;
            System.out.println("[STREAM] Player de streaming ligado.");
        } else {
            System.out.println("[STREAM] Player já está ligado.");
        }
    }

    public void desligar() {
        if (ligado) {
            this.ligado = false;
            this.reproduzindo = false;
            this.conteudoAtual = null;
            System.out.println("[STREAM] Player de streaming desligado.");
        } else {
            System.out.println("[STREAM] Player já está desligado.");
        }
    }

    public void reproduzir(String conteudo) {
        if (!ligado) throw new IllegalStateException("O streaming player está desligado.");
        if (conteudo == null || conteudo.isBlank()) throw new IllegalArgumentException("Conteúdo inválido.");
        this.conteudoAtual = conteudo;
        this.reproduzindo = true;
        System.out.println("[STREAM] Reproduzindo: " + conteudo);
    }

    public void pausar() {
        if (!ligado) throw new IllegalStateException("O streaming player está desligado.");
        if (!reproduzindo) {
            System.out.println("[STREAM] Nenhum conteúdo em reprodução.");
            return;
        }
        this.reproduzindo = false;
        System.out.println("[STREAM] Conteúdo pausado.");
    }

    public void parar() {
        if (!ligado) throw new IllegalStateException("O streaming player está desligado.");
        this.reproduzindo = false;
        this.conteudoAtual = null;
        System.out.println("[STREAM] Reprodução parada.");
    }

    public boolean isLigado() { return ligado; }
    public boolean isReproduzindo() { return reproduzindo; }
    public String getConteudoAtual() { return conteudoAtual; }
}
