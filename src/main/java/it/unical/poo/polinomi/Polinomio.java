package poo.polinomi;

import java.util.Iterator;

public interface Polinomio extends Iterable<Monomio> {

    default public int size() {
        int c = 0;
        Iterator<Monomio> t = iterator();
        while (t.hasNext()) {
            t.next();
            c++;
        }
        return c;
    }// size

    public void add(Monomio m);

    public Polinomio crea(); // metodo factory

    default public Polinomio add(Polinomio p) {
        Polinomio somma = crea();
        for (Monomio m : this)
            somma.add(m);
        for (Monomio m : p)
            somma.add(m);
        return somma;
    }

    default public Polinomio mul(Monomio m) {
        Polinomio prodotto = crea();
        for (Monomio m1 : this) {
            prodotto.add(m1.mul(m));
        }
        return prodotto;
    }

    default public Polinomio derivata() {
        Polinomio d = crea();
        for (Monomio m : this) {
            d.add(new Monomio(m.getCoeff() * m.getGrado(), m.getGrado() - 1));
        }
        return d;
    }

    default public Polinomio mul(Polinomio p) {
        Polinomio prodotto = crea();

        for (Monomio m : this) {
            prodotto = prodotto.add(p.mul(m));
        }
        return prodotto;
    }

    default public double valore(double x) {
        double v = 0.0D;
        for (Monomio m : this) {
            v = v + m.getCoeff() * Math.pow(x, m.getGrado());
        }
        return v;
    }

}
