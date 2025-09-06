package poo.investimenti;

public abstract class PortfolioAstratto extends InvestimentoAstratto implements Portfolio {

    public PortfolioAstratto(String codice) {
        super(codice);
    }

    public double getTasso() {

        double n = 0, valTot = this.getValore();
        for (Investimento inv : this) {
            n = n + inv.getTasso() * (inv.getValore() / valTot);
        }
        return n;
    }

}