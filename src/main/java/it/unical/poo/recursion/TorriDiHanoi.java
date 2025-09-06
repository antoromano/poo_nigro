package poo.recursion;

public class TorriDiHanoi {
    enum Pin {
        SX, CL, DX
    };

    private int n;

    public TorriDiHanoi(int n) {
        if (n <= 1)
            throw new IllegalArgumentException();
        this.n = n;
    }

    private void sposta1disco(Pin da, Pin a) {
        System.out.println("Sposta un disco da " + da + " a " + a);
    }

    private void muovi(int n, Pin src, Pin aux, Pin dst) {
        if (n == 1)
            sposta1disco(src, dst);
        else {
            muovi(n - 1, src, dst, aux);
            sposta1disco(src, dst);
            muovi(n - 1, aux, src, dst);
        }
    }

    public void risolvi() {
        muovi(n, Pin.SX, Pin.CL, Pin.DX);
    }

    public static void main(String[] args) {
        TorriDiHanoi th = new TorriDiHanoi(3);
        th.risolvi();
    }

}
