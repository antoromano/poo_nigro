package poo.polinomi;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class PolinomioSet extends PolinomioAstratto {
    private Set<Monomio> monomi = new TreeSet<>();

    @Override
    public int size() {
        return monomi.size();
    }

    @Override
    public PolinomioSet crea() {
        return new PolinomioSet();
    }

    @Override
    public Iterator<Monomio> iterator() {
        return monomi.iterator();
    }

    @Override
    public void add(Monomio m) {

        if (m.getCoeff() == 0)
            return;
        Iterator<Monomio> it = monomi.iterator();
        Monomio ms = null;
        while (it.hasNext()) {
            ms = it.next();
            if (ms.equals(m)) {
                it.remove();
                break;
            }
        }
        if (ms != null) {
            ms = ms.add(m);
            if (ms.getCoeff() == 0)
                return;
            else {
                monomi.add(ms);
            }
        } else
            monomi.add(m);
    }
}
