package poo.polinomi;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class PolinomioMap extends PolinomioAstratto {
    private Map<Integer, Monomio> monomi = new TreeMap();

    @Override
    public int size() {
        return monomi.size();
    }

    @Override
    public void add(Monomio m) {
        // TODO Auto-generated method stub

    }

    @Override
    public Polinomio crea() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Iterator<Monomio> iterator() {
        // TODO Auto-generated method stub
        return null;
    }
}
