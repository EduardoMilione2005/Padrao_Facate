package controleremoto.dispositivos;

public class SomSurround {
    private boolean ligado;
    private int volume;
    private String modo;

    public SomSurround() {
        this.ligado = false;
        this.volume = 15;
        this.modo = "STEREO";
    }

    public void ligar() {
        if (!ligado) {
            this.ligado = true;
            System.out.println("[SOM] Sistema de som surround ligado.");
        } else {
            System.out.println("[SOM] Sistema já está ligado.");
        }
    }

    public void desligar() {
        if (ligado) {
            this.ligado = false;
            System.out.println("[SOM] Sistema de som surround desligado.");
        } else {
            System.out.println("[SOM] Sistema já está desligado.");
        }
    }

    public void aumentarVolume() {
        if (!ligado) throw new IllegalStateException("O som surround está desligado.");
        if (volume < 100) {
            volume++;
            System.out.println("[SOM] Volume: " + volume);
        } else {
            System.out.println("[SOM] Volume no máximo.");
        }
    }

    public void diminuirVolume() {
        if (!ligado) throw new IllegalStateException("O som surround está desligado.");
        if (volume > 0) {
            volume--;
            System.out.println("[SOM] Volume: " + volume);
        } else {
            System.out.println("[SOM] Volume no mínimo.");
        }
    }

    public void definirModo(String modo) {
        if (!ligado) throw new IllegalStateException("O som surround está desligado.");
        if (modo == null || modo.isBlank()) throw new IllegalArgumentException("Modo inválido.");
        this.modo = modo.toUpperCase();
        System.out.println("[SOM] Modo: " + this.modo);
    }

    public boolean isLigado() { return ligado; }
    public int getVolume() { return volume; }
    public String getModo() { return modo; }
}
