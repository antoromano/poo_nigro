package poo.investimenti;

public abstract class InvestimentoAstratto implements Investimento {
    double tasso;
    String codice;
    double valore;

    @Override
    public String toString() {
        return "Investimento n." + this.getCodice() + " || Tasso : " + this.getTasso() + " || Valore :"
                + this.getValore();
    }

    @Override
    public int hashCode() {
        return codice.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Investimento))
            return false;
        InvestimentoAstratto ia = (InvestimentoAstratto) o;
        return this.getCodice().equals(ia.getCodice());
    }

    public InvestimentoAstratto(String codice) {
        this.codice = codice;
    }

    public int compareTo(Investimento o) {
        InvestimentoAstratto ia = (InvestimentoAstratto) o;
        if (this.getValore() > ia.getValore())
            return -1;
        if (this.getValore() < ia.getValore())
            return 1;

        if (this.getTasso() < ia.getTasso())
            return 1;
        if (this.getTasso() > ia.getTasso())
            return -1;

        return 0;
    }

}
