package poo.investimenti;

public class InvImmobile extends InvestimentoAstratto {
    double valore;
    double tasso;
    String codice;
    String luogo, indiceCatasto;

    public InvImmobile(String codice, double valore, double tasso, String luogo, String indiceCatasto) {
        super(codice);
        if (tasso < 0 || tasso > 1)
            throw new IllegalArgumentException();
        this.tasso = tasso;
        this.valore = valore;
        this.luogo = luogo;
        this.indiceCatasto = indiceCatasto;
    }

    public double getTasso() {
        return this.tasso;
    }

    public String getCodice() {
        return this.codice;
    }

    public double getValore() {
        return this.valore;
    }

    public void setTasso(double l) {
        if (l < 0 || l > 1)
            throw new IllegalArgumentException();
        this.tasso = l;
    }

    public void capitalizza() {
        valore = valore * (1 + tasso);
    }

    public String toString() {
        return super.toString() + " || luogo: " + luogo + " , " + indiceCatasto;
    }
}
