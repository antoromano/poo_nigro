package poo.gestioneLista;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

public abstract class ListaAstratta<T> implements Lista<Nominativo> {

    @Override
    public Nominativo remove(Nominativo n) {
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo nn = it.next();
            if (nn.equals(n)) {
                it.remove();
                return nn;
            }
        }
        return null;
    }

    @Override
    public boolean cerca(Nominativo n) {
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo nn = it.next();
            if (nn.equals(n))
                return true;
        }
        return false;
    }

    @Override
    public Nominativo ricerca(Nominativo n) {
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo nn = it.next();
            if (nn.equals(n))
                return nn;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo n = it.next();
            sb.append(n.toString());
        }
        return sb.toString();
    }

    public int hashCode() {
        int h = 0;
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo n = it.next();
            h = h + n.hashCode();
        }
        return h;
    }

    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ListaAstratta))
            return false;
        ListaAstratta<T> l = (ListaAstratta<T>) o;
        return this.hashCode() == l.hashCode();
    }

    @Override
    public void sort() {
        ArrayList<Nominativo> l = new ArrayList<>();
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo n = it.next();
            l.add(n);
        }
        this.clear();
        l.sort(new ComparatoreNat());
        for (Nominativo n : l) {
            this.add(n);
        }
    }// naturale

    @Override
    public void sort(Comparator<Nominativo> c) {
        ArrayList<Nominativo> l = new ArrayList<>();
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo n = it.next();
            l.add(n);
        }
        this.clear();
        l.sort(c);
        for (Nominativo n : l) {
            this.add(n);
        }
    }// c passato a main

    @Override
    public void sortCodici() {
        ArrayList<Nominativo> l = new ArrayList<>();
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo n = it.next();
            l.add(n);
        }
        this.clear();
        l.sort(new ComparatoreCod());
        for (Nominativo n : l) {
            this.add(n);
        }
    }// per codice
}
