package controleremoto.dispositivos;

public class Televisao {
    private boolean ligada;
    private int volume;
    private int canal;
    private static final int VOLUME_MAXIMO = 100;
    private static final int VOLUME_MINIMO = 0;

    public Televisao() {
        this.ligada = false;
        this.volume = 10;
        this.canal = 1;
    }

    public void ligar() {
        if (!ligada) {
            this.ligada = true;
            System.out.println("[TV] Televisão ligada.");
        } else {
            System.out.println("[TV] Televisão já está ligada.");
        }
    }

    public void desligar() {
        if (ligada) {
            this.ligada = false;
            System.out.println("[TV] Televisão desligada.");
        } else {
            System.out.println("[TV] Televisão já está desligada.");
        }
    }

    public void aumentarVolume() {
        if (!ligada) throw new IllegalStateException("A televisão está desligada.");
        if (volume < VOLUME_MAXIMO) {
            volume++;
            System.out.println("[TV] Volume: " + volume);
        } else {
            System.out.println("[TV] Volume no máximo.");
        }
    }

    public void diminuirVolume() {
        if (!ligada) throw new IllegalStateException("A televisão está desligada.");
        if (volume > VOLUME_MINIMO) {
            volume--;
            System.out.println("[TV] Volume: " + volume);
        } else {
            System.out.println("[TV] Volume no mínimo.");
        }
    }

    public void mudarCanal(int canal) {
        if (!ligada) throw new IllegalStateException("A televisão está desligada.");
        if (canal < 1) throw new IllegalArgumentException("Canal inválido: " + canal);
        this.canal = canal;
        System.out.println("[TV] Canal: " + canal);
    }

    public void proximoCanal() {
        mudarCanal(this.canal + 1);
    }

    public void canalAnterior() {
        if (this.canal > 1) mudarCanal(this.canal - 1);
        else System.out.println("[TV] Já está no primeiro canal.");
    }

    public boolean isLigada() { return ligada; }
    public int getVolume() { return volume; }
    public int getCanal() { return canal; }
}
