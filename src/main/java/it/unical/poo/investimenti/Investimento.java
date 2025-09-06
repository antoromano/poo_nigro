package poo.investimenti;

public interface Investimento extends Comparable<Investimento> {
    public double getTasso(); // tasso di rendimento ,compreso tra 0 e 1

    public void setTasso(double l); // modifica il tasso di rendimento , solleva eccezione se non e tra 0 e 1

    public double getValore(); // valore dell'investimento

    public void capitalizza(); // modifica il valore dell'investimento:
    // Valore nuovo = valore vecchio * (1+tasso)

    public String getCodice(); // codice univoco
    // il comparable è definito in ordide decrescente(per valore),a parita di valore
    // per tasso decrescente
}
