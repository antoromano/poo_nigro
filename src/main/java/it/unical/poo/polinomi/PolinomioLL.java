package poo.polinomi;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class PolinomioLL extends PolinomioAstratto {

    LinkedList<Monomio> lista = new LinkedList<>();

    @Override
    public int size() {
        return lista.size();
    }

    @Override
    public void add(Monomio m) {

        if (m.getCoeff() == 0)
            return;
        ListIterator<Monomio> lit = lista.listIterator();
        boolean flag = false;
        while (lit.hasNext() && !flag) {
            Monomio mc = lit.next();
            if (mc.equals(m)) {
                Monomio nm = m.add(mc);
                if (nm.getCoeff() == 0) {
                    lit.remove();
                } else {
                    lit.set(nm);
                }
                flag = true;
            } else if (mc.compareTo(m) > 0) {
                lit.previous();
                lit.add(m);
                flag = true;
            }
        }
        if (!flag) {
            lit.add(m);
        }
    }

    @Override
    public PolinomioLL crea() {
        return new PolinomioLL(); // co varianza del tipo di ritorno, ossia un tipo di ritorno più specifico
                                  // rispetto al tipo usato nell'interfaccia.
    }

    @Override
    public Iterator<Monomio> iterator() {

        return lista.iterator();
    }

    public static void main(String... args) {
        Polinomio p = new PolinomioLL();
        p.add(new Monomio(-3, 0));
        p.add(new Monomio(4, 2));
        p.add(new Monomio(-7, 5));
        p.add(new Monomio(-8, 2));
        p.add(new Monomio(3, 5));
        p.add(new Monomio(0, 8));
        System.out.println(p.toString());
        Monomio m = new Monomio(3, 2);
        p = p.mul(m);
        System.out.println(p.toString());

    }
}
