package poo.backtracking;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class BackTracking<P, S> {
    protected abstract boolean assegnabile(P p, S s);

    protected abstract void assegna(P ps, S s);

    protected abstract void deassegna(P ps, S s);

    protected abstract void scriviSoluzione(P p);

    private P prossimoPuntoDiScelta(List<P> ps, P p) {
        if (esisteSoluzione(p))
            throw new NoSuchElementException();
        int i = ps.indexOf(p);
        return ps.get(i + 1);
    }

    protected boolean ultimaSoluzione(P p) {
        return false;
    }

    protected boolean esisteSoluzione(P p) {
        return false;
    }

    protected abstract List<P> puntiDiScelta(); // fatto

    protected abstract Collection<S> scelte(P p); // fatto

    protected void tentativo(List<P> ps, P p) {
        Collection<S> sa = scelte(p);
        for (S s : sa) {
            if (ultimaSoluzione(p))
                break;
            if (assegnabile(p, s)) {
                assegna(p, s);
            }
            if (esisteSoluzione(p))
                scriviSoluzione(p);
            else {
                tentativo(ps, prossimoPuntoDiScelta(ps, p));
            }
            deassegna(p, s);
        }
    }

    protected abstract void risolvi(); // fatto
}
