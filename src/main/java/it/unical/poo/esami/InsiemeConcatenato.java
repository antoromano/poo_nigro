package poo.esami;

import java.util.Iterator;

import poo.backtracking.nRegine;

public class InsiemeConcatenato<T> extends InsiemeAstratto<T> {
    private class Nodo<E> {
        Nodo<E> next;
        E info;
    }

    Nodo<T> first, last;
    int size;

    public InsiemeConcatenato() {
        size = 0;
        first = null;
        last = null;
    }

    @Override
    public void add(T x) {
        Nodo<T> nuovo = new Nodo<T>();
        nuovo.info = x;
        nuovo.next = null;

        if (!(this.contains(x))) {

            if (first == null) {
                first = nuovo;
                last = nuovo;
            }
            last.next = nuovo;
            last = nuovo;
            size++;
        }
    }

    @Override
    public void addAll(Insieme<T> i) {
        Iterator<T> it = i.iterator();
        while (it.hasNext()) {
            T y = it.next();
            if (!(this.contains(y))) {
                this.add(y);
            }
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iteratore();
    }

    private class Iteratore implements Iterator<T> {
        Nodo<T> pre = null;
        Nodo<T> cor = first;

        @Override
        public boolean hasNext() {
            return !(cor == null);
        }

        @Override
        public T next() {
            T x = cor.info;
            pre = cor;
            cor = cor.next;
            return x;
        }

        @Override
        public void remove() {

        }

    }

}
