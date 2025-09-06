package poo.backtracking;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Permutazione extends BackTracking<Integer, Integer> {
    Integer[] a;
    Integer[] b = new Integer[a.length];

    public Permutazione(Integer[] a) {
        this.a = a;
    }

    @Override
    protected boolean assegnabile(Integer p, Integer s) {
        for (Integer i : b) {
            if (i == p) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void assegna(Integer ps, Integer s) {
        b[s] = ps;
    }

    @Override
    protected void deassegna(Integer ps, Integer s) {
        // TODO Auto-generated method stub

    }

    @Override
    protected void scriviSoluzione(Integer p) {
        // TODO Auto-generated method stub

    }

    @Override
    protected List puntiDiScelta() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    protected Collection scelte(Integer p) {
        ArrayList<Integer> s = new ArrayList<>();
        for (Integer i : a) {
            if (i != p) {
                s.add(i);
            }
        }
        return s;
    }

    @Override
    protected void risolvi() {
        super.tentativo(a, a[0]);

    }

    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        Permutazione p = new Permutazione(a);
        p.risolvi();
    }

}
