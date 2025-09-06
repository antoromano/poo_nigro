package poo.investimenti;

public interface Portfolio extends Investimento, Iterable<Investimento> {
    void add(Investimento i);

    void remove(String codice);

    Portfolio unfold();
}
